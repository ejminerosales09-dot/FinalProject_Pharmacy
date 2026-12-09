package medistockModel;

import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;

public final class PosService {
    private static final BigDecimal VAT_RATE = new BigDecimal("0.12");
    private static final BigDecimal SENIOR_PWD_DISCOUNT = new BigDecimal("0.20");
    private static final Path SALES_FILE = Path.of("data", "sales.txt");
    private static final List<SaleRecord> SALES = new ArrayList<>();

    public record SaleRecord(String receiptNo, String customer, String payment,
                             BigDecimal total, int itemCount, LocalDate saleDate) { }

    public record Totals(BigDecimal subtotal, BigDecimal discount, BigDecimal vatableSales,
                         BigDecimal vat, BigDecimal vatExemptSales, BigDecimal totalDue) { }

    static {
        loadSales();
    }

    private PosService() { }

    public static List<SaleRecord> getSales() {
        return List.copyOf(SALES);
    }

    public static Totals calculateTotals(BigDecimal subtotal, boolean seniorOrPwd) {
        if (subtotal == null || subtotal.signum() <= 0) {
            return new Totals(BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO,
                    BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO);
        }

        BigDecimal divisor = BigDecimal.ONE.add(VAT_RATE);
        if (seniorOrPwd) {
            BigDecimal exemptSales = subtotal.divide(divisor, 2, RoundingMode.HALF_UP);
            BigDecimal discount = exemptSales.multiply(SENIOR_PWD_DISCOUNT)
                    .setScale(2, RoundingMode.HALF_UP);
            return new Totals(subtotal, discount, BigDecimal.ZERO, BigDecimal.ZERO,
                    exemptSales, exemptSales.subtract(discount));
        }

        BigDecimal vatableSales = subtotal.divide(divisor, 2, RoundingMode.HALF_UP);
        return new Totals(subtotal, BigDecimal.ZERO, vatableSales,
                subtotal.subtract(vatableSales), BigDecimal.ZERO, subtotal);
    }

    public static SaleRecord recordSale(String customer, String payment,
                                        BigDecimal total, int itemCount) throws IOException {
        if (total == null || total.signum() < 0 || itemCount < 0) {
            throw new IllegalArgumentException("Invalid sale totals.");
        }

        String cleanCustomer = customer == null || customer.isBlank()
                ? "Walk-in Customer" : customer.trim();
        String cleanPayment = payment == null || payment.isBlank()
                ? "Cash" : payment.trim();
        SaleRecord sale = new SaleRecord("R-" + System.currentTimeMillis(),
                cleanCustomer, cleanPayment, total, itemCount, LocalDate.now());

        Files.createDirectories(SALES_FILE.getParent());
        String line = String.join("|",
                encode(sale.receiptNo()),
                encode(sale.customer()),
                encode(sale.payment()),
                sale.total().toPlainString(),
                Integer.toString(sale.itemCount()),
                sale.saleDate().toString());
        Files.writeString(SALES_FILE, line + System.lineSeparator(),
                StandardCharsets.UTF_8, StandardOpenOption.CREATE,
                StandardOpenOption.APPEND);
        SALES.add(sale);
        return sale;
    }

    private static void loadSales() {
        try {
            Files.createDirectories(SALES_FILE.getParent());
            if (Files.notExists(SALES_FILE)) {
                Files.createFile(SALES_FILE);
                return;
            }
            for (String line : Files.readAllLines(SALES_FILE, StandardCharsets.UTF_8)) {
                String[] fields = line.split("\\|", -1);
                if (fields.length != 6) continue;
                try {
                    SALES.add(new SaleRecord(
                            decode(fields[0]), decode(fields[1]), decode(fields[2]),
                            new BigDecimal(fields[3]), Integer.parseInt(fields[4]),
                            LocalDate.parse(fields[5])));
                } catch (IllegalArgumentException | DateTimeParseException ignored) {
                }
            }
        } catch (IOException exception) {
            throw new ExceptionInInitializerError(exception);
        }
    }

    private static String encode(String value) {
        return Base64.getUrlEncoder().withoutPadding()
                .encodeToString(value.getBytes(StandardCharsets.UTF_8));
    }

    private static String decode(String value) {
        return new String(Base64.getUrlDecoder().decode(value), StandardCharsets.UTF_8);
    }
}
