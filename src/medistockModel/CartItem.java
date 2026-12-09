package medistockModel;

import java.math.BigDecimal;
import java.util.Objects;

public class CartItem {
    public static final int MIN_QUANTITY = 1;
    public static final int MAX_QUANTITY = 999;

    private final Medicine medicine;
    private int quantity;

    public CartItem(Medicine medicine) {
        this(medicine, MIN_QUANTITY);
    }

    public CartItem(Medicine medicine, int quantity) {
        this.medicine = Objects.requireNonNull(medicine, "medicine");
        this.quantity = clamp(quantity);
    }

    public Medicine getMedicine() { return medicine; }
    public int getQuantity() { return quantity; }
    public BigDecimal getUnitPrice() { return medicine.getSellingPrice(); }

    public int setQuantity(int quantity) {
        this.quantity = clamp(quantity);
        return this.quantity;
    }

    public BigDecimal getLineTotal() {
        return getUnitPrice().multiply(BigDecimal.valueOf(quantity));
    }

    private static int clamp(int quantity) {
        return Math.max(MIN_QUANTITY, Math.min(MAX_QUANTITY, quantity));
    }
}
