// wip for receipt

package medistockGui;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;

public class ReceiptUI extends JFrame {

    public ReceiptUI() {

        setTitle("Receipt - WIP");
        setSize(450, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(null);

        JLabel lblTitle = new JLabel("OFFICIAL RECEIPT");
        lblTitle.setBounds(160, 15, 150, 30);

        JTextArea txtReceipt = new JTextArea();
        txtReceipt.setBounds(40, 60, 340, 280);
        txtReceipt.setEditable(false);
        txtReceipt.setText(
                "PHARMACY POS\n\n"
                + "Customer: Juan Dela Cruz\n"
                + "Medicine: Biogesic\n"
                + "Quantity: 2\n"
                + "Price: ₱10.00\n"
                + "----------------------\n"
                + "TOTAL: ₱20.00\n");

        JButton btnPrint = new JButton("Print");
        btnPrint.setBounds(90, 380, 100, 30);

        JButton btnClose = new JButton("Close");
        btnClose.setBounds(230, 380, 100, 30);

        panel.add(lblTitle);
        panel.add(txtReceipt);
        panel.add(btnPrint);
        panel.add(btnClose);

        add(panel);
    }

    public static void main(String[] args) {

        ReceiptUI rUI = new ReceiptUI();
        rUI.setVisible(true);
    }
}
