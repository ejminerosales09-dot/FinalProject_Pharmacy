package medistockGui;

import javax.swing.table.DefaultTableModel;
import com.formdev.flatlaf.extras.FlatSVGIcon;
import java.awt.Color;
import java.awt.Dimension;
import java.util.Locale;
import javax.swing.JButton;
import javax.swing.SwingConstants;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

public class SaleReceipt extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(SaleReceipt.class.getName());

    public SaleReceipt() {

        initComponents();
        setIconImage(new javax.swing.ImageIcon(getClass().getResource("/mediResources/MediStockLogo.png")).getImage());
        
        //logic for username and role in topbar
        medistockModel.Account acc = MediStockMain.getSignedInAccount();
        if (acc != null) userName.setText(acc.getDisplayName());
        if (acc != null && ("ADMIN".equalsIgnoreCase(acc.getRole()) || "Administrator".equalsIgnoreCase(acc.getRole()))) jLabel7.setText("Administrator");
        else if (acc != null && ("PHARMACIST".equalsIgnoreCase(acc.getRole()) || "Pharmacist".equalsIgnoreCase(acc.getRole()) || "pharmacy".equalsIgnoreCase(acc.getUsername()))) jLabel7.setText("Pharmacist");
        else jLabel7.setText("Staff");

        if (java.beans.Beans.isDesignTime()) {
            return;
        }

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1100, 650);
        setLocationRelativeTo(null);

        installNavigationIcons();

        searchBar.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent event) {
                loadTransactions();
            }

            @Override
            public void removeUpdate(DocumentEvent event) {
                loadTransactions();
            }

            @Override
            public void changedUpdate(DocumentEvent event) {
                loadTransactions();
            }
        });
        loadTransactions();

    }

    private void installNavigationIcons() {
        btnDashboard.setIcon(new FlatSVGIcon("mediResources/btnDashboard.svg", 20, 20));
        btnPOS.setIcon(new FlatSVGIcon("mediResources/btnPOS.svg", 20, 20));
        btnPrescription.setIcon(new FlatSVGIcon("mediResources/btnPrescription.svg", 20, 20));
        btnSaleReceipt.setIcon(new FlatSVGIcon("mediResources/rbtReceipt.svg", 20, 20));
    }

    private void loadTransactions() {

        DefaultTableModel model
                = (DefaultTableModel) tblTransactions.getModel();

        model.setRowCount(0);
        String query = searchBar.getText().trim().toLowerCase(Locale.ROOT);

        for (PointofSaleFrame.SaleRecord sale : PointofSaleFrame.getSales()) {
            if (!matchesSearch(sale, query)) {
                continue;
            }

            model.addRow(new Object[]{
                sale.receiptNo(),
                sale.customer(),
                sale.payment(),
                sale.total(),
                sale.saleDate()

            });
        }
    }

    // Match receipt numbers and customer names while typing.
    private boolean matchesSearch(PointofSaleFrame.SaleRecord sale, String query) {
        if (query.isEmpty()) {
            return true;
        }
        return containsIgnoreCase(sale.receiptNo(), query)
                || containsIgnoreCase(sale.customer(), query);
    }

    private boolean containsIgnoreCase(String value, String query) {
        return value != null && value.toLowerCase(Locale.ROOT).contains(query);
    }

    /**
     * Opens the workspace for the signed-in user.
     */
    public SaleReceipt(String displayName) {
        this();
        if (displayName != null && !displayName.isBlank()) {
            setTitle("MediStock | " + displayName);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        contentPanel = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblTransactions = new javax.swing.JTable();
        jPanel4 = new javax.swing.JPanel();
        searchBar = new javax.swing.JTextField();
        sidebarPanel = new javax.swing.JPanel();
        btnDashboard = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        btnPOS = new javax.swing.JButton();
        btnPrescription = new javax.swing.JButton();
        btnSaleReceipt = new javax.swing.JButton();
        lblWorkspace = new javax.swing.JLabel();
        jPanel6 = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        userName = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );

        jScrollPane1.setBackground(new java.awt.Color(244, 247, 251));

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(900, 500));

        contentPanel.setBackground(new java.awt.Color(244, 247, 251));
        contentPanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel4.setBackground(new java.awt.Color(255, 255, 255));
        jLabel4.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(0, 51, 102));
        jLabel4.setText("Sales and Receipt");
        contentPanel.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, -1, -1));

        tblTransactions.setFont(new java.awt.Font("Liberation Sans", 1, 14)); // NOI18N
        tblTransactions.setForeground(new java.awt.Color(0, 0, 0));
        tblTransactions.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Receipt No", "Customer", "Payment", "Total", "Date"
            }
        ));
        jScrollPane2.setViewportView(tblTransactions);

        contentPanel.add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 60, 740, 380));

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 210, Short.MAX_VALUE)
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );

        contentPanel.add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(460, 280, 210, -1));
        contentPanel.add(searchBar, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 30, 450, -1));

        sidebarPanel.setBackground(new java.awt.Color(23, 53, 109));
        sidebarPanel.setPreferredSize(new java.awt.Dimension(160, 480));
        sidebarPanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btnDashboard.setBackground(new java.awt.Color(23, 53, 109));
        btnDashboard.setFont(new java.awt.Font("Segoe UI Semibold", 1, 18)); // NOI18N
        btnDashboard.setForeground(new java.awt.Color(255, 255, 255));
        btnDashboard.setText("Dashboard");
        btnDashboard.setBorderPainted(false);
        btnDashboard.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnDashboard.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnDashboard.setPreferredSize(new java.awt.Dimension(120, 3));
        btnDashboard.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDashboardActionPerformed(evt);
            }
        });
        sidebarPanel.add(btnDashboard, new org.netbeans.lib.awtextra.AbsoluteConstraints(16, 157, 190, 45));

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/mediResources/lblDashboardLogo.png"))); // NOI18N
        sidebarPanel.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 6, -1, -1));

        btnPOS.setBackground(new java.awt.Color(23, 53, 109));
        btnPOS.setFont(new java.awt.Font("Segoe UI Semibold", 1, 18)); // NOI18N
        btnPOS.setForeground(new java.awt.Color(255, 255, 255));
        btnPOS.setText("Point of Sale");
        btnPOS.setBorderPainted(false);
        btnPOS.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnPOS.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnPOS.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPOSActionPerformed(evt);
            }
        });
        sidebarPanel.add(btnPOS, new org.netbeans.lib.awtextra.AbsoluteConstraints(16, 205, 190, 45));

        btnPrescription.setBackground(new java.awt.Color(23, 53, 109));
        btnPrescription.setFont(new java.awt.Font("Segoe UI Semibold", 1, 18)); // NOI18N
        btnPrescription.setForeground(new java.awt.Color(255, 255, 255));
        btnPrescription.setText("Prescription");
        btnPrescription.setBorderPainted(false);
        btnPrescription.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnPrescription.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnPrescription.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPrescriptionActionPerformed(evt);
            }
        });
        sidebarPanel.add(btnPrescription, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 250, 205, 45));

        btnSaleReceipt.setBackground(new java.awt.Color(23, 53, 109));
        btnSaleReceipt.setFont(new java.awt.Font("Segoe UI Semibold", 1, 18)); // NOI18N
        btnSaleReceipt.setForeground(new java.awt.Color(255, 255, 255));
        btnSaleReceipt.setText("Sales & Receipt");
        btnSaleReceipt.setBorderPainted(false);
        btnSaleReceipt.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnSaleReceipt.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnSaleReceipt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSaleReceiptActionPerformed(evt);
            }
        });
        sidebarPanel.add(btnSaleReceipt, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 290, 190, 45));

        lblWorkspace.setFont(new java.awt.Font("Segoe UI Black", 1, 16)); // NOI18N
        lblWorkspace.setForeground(new java.awt.Color(255, 255, 255));
        lblWorkspace.setText("MAIN WORKSPACE");
        sidebarPanel.add(lblWorkspace, new org.netbeans.lib.awtextra.AbsoluteConstraints(31, 133, -1, -1));

        jPanel6.setBackground(new java.awt.Color(255, 255, 255));

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jLabel2.setForeground(new java.awt.Color(109, 124, 144));
        jLabel2.setText("Pharmacy Operation /");

        jLabel5.setText("Sale & Receipt");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addComponent(jLabel2)
                .addGap(2, 2, 2)
                .addComponent(jLabel5))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel2)
                    .addComponent(jLabel5))
                .addContainerGap(16, Short.MAX_VALUE))
        );

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        userName.setText("Pharmacy Admin");
        jPanel3.add(userName, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 0, -1, 17));

        jLabel7.setText("Administrator");
        jPanel3.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 18, -1, -1));

        jButton1.setBackground(new java.awt.Color(252, 5, 5));
        jButton1.setText("Sign Out");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel3.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(204, 6, 90, -1));

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 294, Short.MAX_VALUE)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(17, 17, 17))
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 4, Short.MAX_VALUE))
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(sidebarPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 224, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(contentPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(sidebarPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(contentPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents
//--------------------------------------button functions--------------------------------------


    private void btnDashboardActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDashboardActionPerformed
        dispose();
        MediStockMain main = new MediStockMain();
        main.setLocationRelativeTo(null);
        main.setVisible(true);
    }//GEN-LAST:event_btnDashboardActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        dispose();
        Login loginFrame = new Login();
        loginFrame.setLocationRelativeTo(null);
        loginFrame.setVisible(true);
    }//GEN-LAST:event_jButton1ActionPerformed

    private void btnPOSActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPOSActionPerformed
        dispose();
        PointofSaleFrame pos = new PointofSaleFrame();
        pos.setLocationRelativeTo(null);
        pos.setVisible(true);
    }//GEN-LAST:event_btnPOSActionPerformed

    private void btnPrescriptionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPrescriptionActionPerformed
        dispose();
        Prescription rx = new Prescription();
        rx.setLocationRelativeTo(null);
        rx.setVisible(true);
    }//GEN-LAST:event_btnPrescriptionActionPerformed

    private void btnSaleReceiptActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSaleReceiptActionPerformed
    }//GEN-LAST:event_btnSaleReceiptActionPerformed

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new SaleReceipt().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnDashboard;
    private javax.swing.JButton btnPOS;
    private javax.swing.JButton btnPrescription;
    private javax.swing.JButton btnSaleReceipt;
    private javax.swing.JPanel contentPanel;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel lblWorkspace;
    private javax.swing.JTextField searchBar;
    private javax.swing.JPanel sidebarPanel;
    private javax.swing.JTable tblTransactions;
    private javax.swing.JLabel userName;
    // End of variables declaration//GEN-END:variables

}
