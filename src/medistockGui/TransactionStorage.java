package medistockGui;

import java.util.ArrayList;

/**
 *
 * @author rend
 */
public class TransactionStorage {

    private static final ArrayList<SalesTransaction> transactions
            = new ArrayList<>();

    public static void addTransaction(
            SalesTransaction transaction) {

        transactions.add(transaction);
    }

    public static ArrayList<SalesTransaction> getTransactions() {

        return transactions;
    }
}
