// ui for inventory(wip)
package medistockGui;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;

public class InventoryUI extends JFrame {

    private JLabel lblTitle;
    private JLabel lblName;
    private JLabel lblQty;
    private JLabel lblPrice;

    private JTextField txtName;
    private JTextField txtQty;
    private JTextField txtPrice;

    private JButton btnAdd;
    private JButton btnUpdate;
    private JButton btnDelete;

    private JTable table;
    private JScrollPane scrollPane;

    private JPanel panel;

    public InventoryUI() {
        setTitle("Medicine Inventory - WIP"); //WIP - Work In Progress
        setSize(700, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        panel = new JPanel();
        panel.setLayout(null);

        lblTitle = new JLabel("Medicine Inventory");
        lblTitle.setBounds(20, 10, 100, 25);

        lblName = new JLabel("Medicine Name:");
        lblName.setBounds(20, 50, 120, 25);

        txtName = new JTextField();
        txtName.setBounds(140, 50, 150, 25);

        lblQty = new JLabel("Quantity:");
        lblQty.setBounds(20, 90, 120, 25);

        txtQty = new JTextField();
        txtQty.setBounds(140, 90, 150, 25);

        lblPrice = new JLabel("Price:");
        lblPrice.setBounds(20, 130, 120, 25);

        txtPrice = new JTextField();
        txtPrice.setBounds(140, 130, 150, 25);

        btnAdd = new JButton("Add");
        btnAdd.setBounds(20, 180, 80, 30);

        btnUpdate = new JButton("Update");
        btnUpdate.setBounds(110, 180, 90, 30);

        btnDelete = new JButton("Delete");
        btnDelete.setBounds(210, 180, 90, 30);

        table = new JTable(
                new Object[][]{},
                new String[]{
                    "ID",
                    "Medicine",
                    "Quantity",
                    "Price"
                }
        );

        scrollPane = new JScrollPane(table);
        scrollPane.setBounds(330, 40, 330, 250);

        panel.add(lblTitle);
        panel.add(lblName);
        panel.add(txtName);
        panel.add(lblQty);
        panel.add(txtQty);
        panel.add(lblPrice);
        panel.add(txtPrice);
        panel.add(btnAdd);
        panel.add(btnUpdate);
        panel.add(btnDelete);
        panel.add(scrollPane);

        add(panel);
    }

    public static void main(String[] args) {
        InventoryUI invenUI = new InventoryUI();
        invenUI.setVisible(true);
    }

}
