package medistockGui;

/**
 *
 * @author rend
 */
public class SalesTransaction {

    private String receiptNo;
    private String customer;
    private String payment;
    private double total;

    public SalesTransaction(
            String receiptNo,
            String customer,
            String payment,
            double total) {

        this.receiptNo = receiptNo;
        this.customer = customer;
        this.payment = payment;
        this.total = total;
    }

    public String getReceiptNo() {
        return receiptNo;
    }

    public String getCustomer() {
        return customer;
    }

    public String getPayment() {
        return payment;
    }

    public double getTotal() {
        return total;
    }
}
