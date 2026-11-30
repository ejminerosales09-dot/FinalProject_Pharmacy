
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;

public class ExpenseUI extends JFrame {

    private JPanel panel;

    private JLabel lblTitle;
    private JLabel lblCategory;
    private JLabel lblAmount;
    private JLabel lblDate;

    private JTextField txtCategory;
    private JTextField txtAmount;
    private JTextField txtDate;

    private JButton btnAddExpense;
    private JButton btnClear;

    private JTable tblExpenses;
    private JScrollPane scrollPane;

    public ExpenseUI() {
        setTitle("Expense Management - WIP"); //again, WIP - Work In Progress 
        setSize(750, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        panel = new JPanel();
        panel.setLayout(null);

        lblTitle = new JLabel("Expense Tracker");
        lblTitle.setBounds(20, 15, 150, 25);

        lblCategory = new JLabel("Category:");
        lblCategory.setBounds(20, 60, 80, 25);

        txtCategory = new JTextField();
        txtCategory.setBounds(90, 60, 150, 25);

        lblAmount = new JLabel("Amount:");
        lblAmount.setBounds(270, 60, 80, 25);

        txtAmount = new JTextField();
        txtAmount.setBounds(340, 60, 120, 25);

        lblDate = new JLabel("Date:");
        lblDate.setBounds(490, 60, 60, 25);

        txtDate = new JTextField();
        txtDate.setBounds(540, 60, 120, 25);

        btnAddExpense = new JButton("Record");
        btnAddExpense.setBounds(200, 110, 100, 30);

        btnClear = new JButton("Clear");
        btnClear.setBounds(330, 110, 100, 30);

        tblExpenses = new JTable(
                new Object[][]{},
                new String[]{
                    "Expense ID",
                    "Category",
                    "Amount",
                    "Date"
                }
        );

        scrollPane = new JScrollPane(tblExpenses);
        scrollPane.setBounds(20, 170, 690, 200);

        panel.add(lblTitle);
        panel.add(lblCategory);
        panel.add(txtCategory);
        panel.add(lblAmount);
        panel.add(txtAmount);
        panel.add(lblDate);
        panel.add(txtDate);
        panel.add(btnAddExpense);
        panel.add(btnClear);
        panel.add(scrollPane);

        add(panel);
    }

    public static void main(String[] args) {
        ExpenseUI expUI = new ExpenseUI();
        expUI.setVisible(true);
    }
}
