//wip for sales

package medistockGui;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class SalesUI extends JFrame {

    public SalesUI() {

        setTitle("Sales Module - WIP");
        setSize(700, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(null);

        JLabel lblTitle = new JLabel("PHARMACY SALES");
        lblTitle.setBounds(280, 20, 200, 30);

        JLabel lblMedicine = new JLabel("Medicine:");
        lblMedicine.setBounds(40, 80, 100, 25);

        JComboBox<String> cmbMedicine = new JComboBox<>();
        cmbMedicine.addItem("Biogesic");
        cmbMedicine.addItem("Amoxicillin");
        cmbMedicine.addItem("Cetirizine");
        cmbMedicine.setBounds(140, 80, 180, 25);

        JLabel lblQuantity = new JLabel("Quantity:");
        lblQuantity.setBounds(40, 120, 100, 25);

        JTextField txtQuantity = new JTextField();
        txtQuantity.setBounds(140, 120, 180, 25);

        JLabel lblPrice = new JLabel("Price:");
        lblPrice.setBounds(40, 160, 100, 25);

        JTextField txtPrice = new JTextField();
        txtPrice.setBounds(140, 160, 180, 25);
        txtPrice.setEditable(false);

        JLabel lblCustomer = new JLabel("Customer:");
        lblCustomer.setBounds(40, 200, 100, 25);

        JTextField txtCustomer = new JTextField();
        txtCustomer.setBounds(140, 200, 180, 25);

        JButton btnCompute = new JButton("Compute");
        btnCompute.setBounds(80, 280, 100, 30);

        JButton btnReceipt = new JButton("Generate Receipt");
        btnReceipt.setBounds(200, 280, 150, 30);

        JLabel lblPreview = new JLabel("Transaction Preview");
        lblPreview.setBounds(420, 80, 150, 25);

        JTextField txtPreview = new JTextField();
        txtPreview.setBounds(420, 110, 220, 150);

        panel.add(lblTitle);

        panel.add(lblMedicine);
        panel.add(cmbMedicine);

        panel.add(lblQuantity);
        panel.add(txtQuantity);

        panel.add(lblPrice);
        panel.add(txtPrice);

        panel.add(lblCustomer);
        panel.add(txtCustomer);

        panel.add(btnCompute);
        panel.add(btnReceipt);

        panel.add(lblPreview);
        panel.add(txtPreview);

        add(panel);
    }

    public static void main(String[] args) {

        SalesUI sUI = new SalesUI();
        sUI.setVisible(true);
    }
}
