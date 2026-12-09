package medistockGui;

import com.formdev.flatlaf.extras.FlatSVGIcon;
import java.awt.Color;
import java.awt.Dimension;
import javax.swing.JButton;
import javax.swing.SwingConstants;

public class SaleReceipt extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(SaleReceipt.class.getName());

    public SaleReceipt() {
        initComponents();

        if (java.beans.Beans.isDesignTime()) {
            return;
        }

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);
        installNavigationIcons();
    }

    private void installNavigationIcons() {
        btnDashboard.setIcon(new FlatSVGIcon("mediResources/btnDashboard.svg", 20, 20));
        btnPOS.setIcon(new FlatSVGIcon("mediResources/btnPOS.svg", 20, 20));
        btnPrescription.setIcon(new FlatSVGIcon("mediResources/btnPrescription.svg", 20, 20));
        btnInventory.setIcon(new FlatSVGIcon("mediResources/btnInvetoryIcon.svg", 20, 20));
        btnSaleReceipt.setIcon(new FlatSVGIcon("mediResources/rbtReceipt.svg", 20, 20));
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
        topbarPanel = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        jBtn8 = new javax.swing.JButton();
        jBtn9 = new javax.swing.JButton();
        jBtn4 = new javax.swing.JButton();
        jBtn5 = new javax.swing.JButton();
        jBtn6 = new javax.swing.JButton();
        jBtn1 = new javax.swing.JButton();
        jBtn2 = new javax.swing.JButton();
        jBtn3 = new javax.swing.JButton();
        jBtn0 = new javax.swing.JButton();
        jBtnDecimal = new javax.swing.JButton();
        jBtnClear = new javax.swing.JButton();
        jBtn7 = new javax.swing.JButton();
        jPanel5 = new javax.swing.JPanel();
        jButton4 = new javax.swing.JButton();
        jButton16 = new javax.swing.JButton();
        jButton17 = new javax.swing.JButton();
        jButton18 = new javax.swing.JButton();
        jButton19 = new javax.swing.JButton();
        jButton20 = new javax.swing.JButton();
        jButton21 = new javax.swing.JButton();
        jButton22 = new javax.swing.JButton();
        jButton23 = new javax.swing.JButton();
        jButton24 = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jPanel7 = new javax.swing.JPanel();
        jPanel8 = new javax.swing.JPanel();
        jPanel9 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jTxtTotal = new javax.swing.JTextField();
        jTxtSubTotal = new javax.swing.JTextField();
        jTxtTax = new javax.swing.JTextField();
        jPanel11 = new javax.swing.JPanel();
        jLabel11 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jTxtDisplay = new javax.swing.JTextField();
        jTxtChange = new javax.swing.JTextField();
        jComboBox1 = new javax.swing.JComboBox<>();
        jPanel12 = new javax.swing.JPanel();
        jBtnPrint = new javax.swing.JButton();
        jBtnPay = new javax.swing.JButton();
        jButton26 = new javax.swing.JButton();
        jBtnReset = new javax.swing.JButton();
        jBtnExit = new javax.swing.JButton();
        jBtnRemove = new javax.swing.JButton();
        jTxtBarcode = new javax.swing.JTextField();
        sidebarPanel = new javax.swing.JPanel();
        btnDashboard = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        btnPOS = new javax.swing.JButton();
        btnInventory = new javax.swing.JButton();
        btnPrescription = new javax.swing.JButton();
        btnSaleReceipt = new javax.swing.JButton();
        lblWorkspace = new javax.swing.JLabel();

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

        topbarPanel.setBackground(new java.awt.Color(255, 255, 255));
        topbarPanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel6.setText("Pharmacy Admin");
        jPanel3.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 0, -1, 17));

        jLabel7.setText("Administrator");
        jPanel3.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 18, -1, -1));

        jButton1.setBackground(new java.awt.Color(252, 5, 5));
        jButton1.setText("Sign Out");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel3.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(204, 6, -1, -1));

        topbarPanel.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(460, 6, -1, -1));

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

        topbarPanel.add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, 46));

        jLabel4.setBackground(new java.awt.Color(255, 255, 255));
        jLabel4.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(0, 51, 102));
        jLabel4.setText("Sales and Receipt");
        topbarPanel.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 50, -1, -1));

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));
        jPanel4.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.LOWERED));
        jPanel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jBtn8.setFont(new java.awt.Font("Liberation Sans", 1, 13)); // NOI18N
        jBtn8.setText("8");
        jBtn8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtn8ActionPerformed(evt);
            }
        });
        jPanel4.add(jBtn8, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 0, 60, 60));

        jBtn9.setFont(new java.awt.Font("Liberation Sans", 1, 13)); // NOI18N
        jBtn9.setText("9");
        jBtn9.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtn9ActionPerformed(evt);
            }
        });
        jPanel4.add(jBtn9, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 0, 60, 60));

        jBtn4.setFont(new java.awt.Font("Liberation Sans", 1, 13)); // NOI18N
        jBtn4.setText("4");
        jBtn4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtn4ActionPerformed(evt);
            }
        });
        jPanel4.add(jBtn4, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 70, 60, 60));

        jBtn5.setFont(new java.awt.Font("Liberation Sans", 1, 13)); // NOI18N
        jBtn5.setText("5");
        jBtn5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtn5ActionPerformed(evt);
            }
        });
        jPanel4.add(jBtn5, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 70, 60, 60));

        jBtn6.setFont(new java.awt.Font("Liberation Sans", 1, 13)); // NOI18N
        jBtn6.setText("6");
        jBtn6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtn6ActionPerformed(evt);
            }
        });
        jPanel4.add(jBtn6, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 70, 60, 60));

        jBtn1.setFont(new java.awt.Font("Liberation Sans", 1, 13)); // NOI18N
        jBtn1.setText("1");
        jBtn1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtn1ActionPerformed(evt);
            }
        });
        jPanel4.add(jBtn1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 140, 60, 60));

        jBtn2.setFont(new java.awt.Font("Liberation Sans", 1, 13)); // NOI18N
        jBtn2.setText("2");
        jBtn2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtn2ActionPerformed(evt);
            }
        });
        jPanel4.add(jBtn2, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 140, 60, 60));

        jBtn3.setFont(new java.awt.Font("Liberation Sans", 1, 13)); // NOI18N
        jBtn3.setText("3");
        jBtn3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtn3ActionPerformed(evt);
            }
        });
        jPanel4.add(jBtn3, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 140, 60, 60));

        jBtn0.setFont(new java.awt.Font("Liberation Sans", 1, 13)); // NOI18N
        jBtn0.setText("0");
        jBtn0.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtn0ActionPerformed(evt);
            }
        });
        jPanel4.add(jBtn0, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 210, 60, 60));

        jBtnDecimal.setFont(new java.awt.Font("Liberation Sans", 1, 13)); // NOI18N
        jBtnDecimal.setText(".");
        jBtnDecimal.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtnDecimalActionPerformed(evt);
            }
        });
        jPanel4.add(jBtnDecimal, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 210, 60, 60));

        jBtnClear.setFont(new java.awt.Font("Liberation Sans", 1, 13)); // NOI18N
        jBtnClear.setText("C");
        jBtnClear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtnClearActionPerformed(evt);
            }
        });
        jPanel4.add(jBtnClear, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 210, 60, 60));

        jBtn7.setFont(new java.awt.Font("Liberation Sans", 1, 13)); // NOI18N
        jBtn7.setText("7");
        jBtn7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtn7ActionPerformed(evt);
            }
        });
        jPanel4.add(jBtn7, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 60, 60));

        topbarPanel.add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 90, 200, 270));

        jPanel5.setBackground(new java.awt.Color(255, 255, 255));
        jPanel5.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.LOWERED));
        jPanel5.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        jPanel5.add(jButton4, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 0, 60, 60));
        jPanel5.add(jButton16, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 60, 60));
        jPanel5.add(jButton17, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 0, 60, 60));
        jPanel5.add(jButton18, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 0, 60, 60));
        jPanel5.add(jButton19, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 0, 60, 60));
        jPanel5.add(jButton20, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 70, 60, 60));
        jPanel5.add(jButton21, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 70, 60, 60));
        jPanel5.add(jButton22, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 70, 60, 60));
        jPanel5.add(jButton23, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 70, 60, 60));
        jPanel5.add(jButton24, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 70, 60, 60));

        topbarPanel.add(jPanel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 90, 340, 130));

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Item", "Qty", "Amount"
            }
        ));
        jScrollPane2.setViewportView(jTable1);

        topbarPanel.add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 90, 160, 240));

        jPanel7.setBackground(new java.awt.Color(255, 255, 255));
        jPanel7.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.LOWERED));
        jPanel7.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel8.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        jPanel7.add(jPanel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 370, 720, 110));

        jPanel9.setBackground(new java.awt.Color(204, 204, 204));
        jPanel9.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.LOWERED));
        jPanel9.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setBackground(new java.awt.Color(255, 255, 255));
        jLabel1.setFont(new java.awt.Font("Liberation Sans", 1, 13)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 0, 0));
        jLabel1.setText("Total:");
        jPanel9.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 70, -1, -1));

        jLabel8.setBackground(new java.awt.Color(255, 255, 255));
        jLabel8.setFont(new java.awt.Font("Liberation Sans", 1, 13)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(0, 0, 0));
        jLabel8.setText("SubTotal:");
        jPanel9.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, -1, -1));

        jLabel9.setBackground(new java.awt.Color(255, 255, 255));
        jLabel9.setFont(new java.awt.Font("Liberation Sans", 1, 13)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(0, 0, 0));
        jLabel9.setText("Tax:");
        jPanel9.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 40, -1, -1));

        jTxtTotal.setBackground(new java.awt.Color(204, 204, 204));
        jTxtTotal.setFont(new java.awt.Font("Liberation Sans", 1, 13)); // NOI18N
        jTxtTotal.setForeground(new java.awt.Color(0, 0, 0));
        jPanel9.add(jTxtTotal, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 70, 120, -1));

        jTxtSubTotal.setBackground(new java.awt.Color(204, 204, 204));
        jTxtSubTotal.setFont(new java.awt.Font("Liberation Sans", 1, 13)); // NOI18N
        jTxtSubTotal.setForeground(new java.awt.Color(0, 0, 0));
        jPanel9.add(jTxtSubTotal, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 10, 120, -1));

        jTxtTax.setBackground(new java.awt.Color(204, 204, 204));
        jTxtTax.setFont(new java.awt.Font("Liberation Sans", 1, 13)); // NOI18N
        jTxtTax.setForeground(new java.awt.Color(0, 0, 0));
        jPanel9.add(jTxtTax, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 40, 120, -1));

        jPanel7.add(jPanel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 10, 220, 100));

        jPanel11.setBackground(new java.awt.Color(204, 204, 204));
        jPanel11.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.LOWERED));
        jPanel11.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel11.setBackground(new java.awt.Color(255, 255, 255));
        jLabel11.setFont(new java.awt.Font("Liberation Sans", 1, 13)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(0, 0, 0));
        jLabel11.setText("Cash:");
        jPanel11.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 40, -1, -1));

        jLabel10.setBackground(new java.awt.Color(255, 255, 255));
        jLabel10.setFont(new java.awt.Font("Liberation Sans", 1, 13)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(0, 0, 0));
        jLabel10.setText("Payment Method:");
        jPanel11.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, -1, -1));

        jLabel12.setBackground(new java.awt.Color(255, 255, 255));
        jLabel12.setFont(new java.awt.Font("Liberation Sans", 1, 13)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(0, 0, 0));
        jLabel12.setText("Change:");
        jPanel11.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 70, -1, -1));

        jTxtDisplay.setBackground(new java.awt.Color(204, 204, 204));
        jTxtDisplay.setFont(new java.awt.Font("Liberation Sans", 1, 13)); // NOI18N
        jTxtDisplay.setForeground(new java.awt.Color(0, 0, 0));
        jPanel11.add(jTxtDisplay, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 40, 120, -1));

        jTxtChange.setBackground(new java.awt.Color(204, 204, 204));
        jTxtChange.setFont(new java.awt.Font("Liberation Sans", 1, 13)); // NOI18N
        jTxtChange.setForeground(new java.awt.Color(0, 0, 0));
        jPanel11.add(jTxtChange, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 70, 120, -1));

        jComboBox1.setBackground(new java.awt.Color(153, 153, 153));
        jComboBox1.setFont(new java.awt.Font("Liberation Sans", 1, 13)); // NOI18N
        jComboBox1.setForeground(new java.awt.Color(0, 0, 0));
        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Cash", "Visa Card", "Master Card" }));
        jPanel11.add(jComboBox1, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 10, 70, -1));

        jPanel7.add(jPanel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 10, 230, 100));

        jPanel12.setBackground(new java.awt.Color(204, 204, 204));
        jPanel12.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.LOWERED));
        jPanel12.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jBtnPrint.setText("Print");
        jPanel12.add(jBtnPrint, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 40, -1, -1));

        jBtnPay.setText("Pay");
        jPanel12.add(jBtnPay, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, -1, -1));

        jButton26.setText("jButton2");
        jPanel12.add(jButton26, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 40, 70, -1));

        jBtnReset.setText("Reset");
        jPanel12.add(jBtnReset, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 10, 80, -1));

        jBtnExit.setText("Exit");
        jBtnExit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtnExitActionPerformed(evt);
            }
        });
        jPanel12.add(jBtnExit, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 70, 180, -1));

        jBtnRemove.setText("Remove");
        jPanel12.add(jBtnRemove, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 40, 80, -1));

        jPanel7.add(jPanel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 10, 220, 100));

        topbarPanel.add(jPanel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 370, 720, 110));
        topbarPanel.add(jTxtBarcode, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 330, 160, 30));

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

        btnInventory.setBackground(new java.awt.Color(23, 53, 109));
        btnInventory.setFont(new java.awt.Font("Segoe UI Semibold", 1, 18)); // NOI18N
        btnInventory.setForeground(new java.awt.Color(255, 255, 255));
        btnInventory.setText("Medicine Inventory");
        btnInventory.setBorderPainted(false);
        btnInventory.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnInventory.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnInventory.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnInventoryActionPerformed(evt);
            }
        });
        sidebarPanel.add(btnInventory, new org.netbeans.lib.awtextra.AbsoluteConstraints(16, 253, -1, 45));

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
        sidebarPanel.add(btnPrescription, new org.netbeans.lib.awtextra.AbsoluteConstraints(16, 301, 205, 45));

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
        sidebarPanel.add(btnSaleReceipt, new org.netbeans.lib.awtextra.AbsoluteConstraints(16, 349, 190, 45));

        lblWorkspace.setFont(new java.awt.Font("Segoe UI Black", 1, 16)); // NOI18N
        lblWorkspace.setForeground(new java.awt.Color(255, 255, 255));
        lblWorkspace.setText("MAIN WORKSPACE");
        sidebarPanel.add(lblWorkspace, new org.netbeans.lib.awtextra.AbsoluteConstraints(31, 133, -1, -1));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(sidebarPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 224, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(topbarPanel, javax.swing.GroupLayout.DEFAULT_SIZE, 870, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(sidebarPanel, javax.swing.GroupLayout.DEFAULT_SIZE, 500, Short.MAX_VALUE)
            .addComponent(topbarPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnDashboardActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDashboardActionPerformed
        dispose();
        MediStockMain main = new MediStockMain();
        main.setLocationRelativeTo(null);
        main.setVisible(true);
    }//GEN-LAST:event_btnDashboardActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        dispose();
        LoginFrame loginFrame = new LoginFrame();
        loginFrame.setLocationRelativeTo(null);
        loginFrame.setVisible(true);
    }//GEN-LAST:event_jButton1ActionPerformed

    private void btnPOSActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPOSActionPerformed
        dispose();
        PointofSaleFrame pos = new PointofSaleFrame();
        pos.setLocationRelativeTo(null);
        pos.setVisible(true);
    }//GEN-LAST:event_btnPOSActionPerformed

    private void btnInventoryActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnInventoryActionPerformed
        dispose();
        MedicineInventory inv = new MedicineInventory();
        inv.setLocationRelativeTo(null);
        inv.setVisible(true);
    }//GEN-LAST:event_btnInventoryActionPerformed

    private void btnPrescriptionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPrescriptionActionPerformed
        dispose();
        Prescription rx = new Prescription();
        rx.setLocationRelativeTo(null);
        rx.setVisible(true);
    }//GEN-LAST:event_btnPrescriptionActionPerformed

    private void btnSaleReceiptActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSaleReceiptActionPerformed
    }//GEN-LAST:event_btnSaleReceiptActionPerformed

    private void jBtnExitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnExitActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jBtnExitActionPerformed

    private void jBtn0ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtn0ActionPerformed
        String pressCalc = jTxtDisplay.getText();

        if (pressCalc == "") {
            jTxtDisplay.setText(jBtn0.getText());
        } else {
            pressCalc = jTxtDisplay.getText() + jBtn0.getText();
            jTxtDisplay.setText(pressCalc);
        }
    }//GEN-LAST:event_jBtn0ActionPerformed

    private void jBtn1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtn1ActionPerformed
        String pressCalc = jTxtDisplay.getText();

        if (pressCalc == "") {
            jTxtDisplay.setText(jBtn1.getText());
        } else {
            pressCalc = jTxtDisplay.getText() + jBtn1.getText();
            jTxtDisplay.setText(pressCalc);
        }
    }//GEN-LAST:event_jBtn1ActionPerformed

    private void jBtn2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtn2ActionPerformed
        String pressCalc = jTxtDisplay.getText();

        if (pressCalc == "") {
            jTxtDisplay.setText(jBtn2.getText());
        } else {
            pressCalc = jTxtDisplay.getText() + jBtn2.getText();
            jTxtDisplay.setText(pressCalc);
        }
    }//GEN-LAST:event_jBtn2ActionPerformed

    private void jBtn3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtn3ActionPerformed
        String pressCalc = jTxtDisplay.getText();

        if (pressCalc == "") {
            jTxtDisplay.setText(jBtn3.getText());
        } else {
            pressCalc = jTxtDisplay.getText() + jBtn3.getText();
            jTxtDisplay.setText(pressCalc);
        }
    }//GEN-LAST:event_jBtn3ActionPerformed

    private void jBtn4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtn4ActionPerformed
        String pressCalc = jTxtDisplay.getText();

        if (pressCalc == "") {
            jTxtDisplay.setText(jBtn4.getText());
        } else {
            pressCalc = jTxtDisplay.getText() + jBtn4.getText();
            jTxtDisplay.setText(pressCalc);
        }
    }//GEN-LAST:event_jBtn4ActionPerformed

    private void jBtn5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtn5ActionPerformed
        String pressCalc = jTxtDisplay.getText();

        if (pressCalc == "") {
            jTxtDisplay.setText(jBtn5.getText());
        } else {
            pressCalc = jTxtDisplay.getText() + jBtn5.getText();
            jTxtDisplay.setText(pressCalc);
        }
    }//GEN-LAST:event_jBtn5ActionPerformed

    private void jBtn6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtn6ActionPerformed
        String pressCalc = jTxtDisplay.getText();

        if (pressCalc == "") {
            jTxtDisplay.setText(jBtn6.getText());
        } else {
            pressCalc = jTxtDisplay.getText() + jBtn6.getText();
            jTxtDisplay.setText(pressCalc);
        }
    }//GEN-LAST:event_jBtn6ActionPerformed

    private void jBtn7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtn7ActionPerformed
        String pressCalc = jTxtDisplay.getText();

        if (pressCalc == "") {
            jTxtDisplay.setText(jBtn7.getText());
        } else {
            pressCalc = jTxtDisplay.getText() + jBtn7.getText();
            jTxtDisplay.setText(pressCalc);
        }
    }//GEN-LAST:event_jBtn7ActionPerformed

    private void jBtn8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtn8ActionPerformed
        String pressCalc = jTxtDisplay.getText();

        if (pressCalc == "") {
            jTxtDisplay.setText(jBtn8.getText());
        } else {
            pressCalc = jTxtDisplay.getText() + jBtn8.getText();
            jTxtDisplay.setText(pressCalc);
        }
    }//GEN-LAST:event_jBtn8ActionPerformed

    private void jBtn9ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtn9ActionPerformed
        String pressCalc = jTxtDisplay.getText();

        if (pressCalc == "") {
            jTxtDisplay.setText(jBtn9.getText());
        } else {
            pressCalc = jTxtDisplay.getText() + jBtn9.getText();
            jTxtDisplay.setText(pressCalc);
        }
    }//GEN-LAST:event_jBtn9ActionPerformed

    private void jBtnDecimalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnDecimalActionPerformed
    }//GEN-LAST:event_jBtnDecimalActionPerformed

    private void jBtnClearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnClearActionPerformed
        jTxtDisplay.setText("");
        jTxtChange.setText("");
    }//GEN-LAST:event_jBtnClearActionPerformed

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new SaleReceipt().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnDashboard;
    private javax.swing.JButton btnInventory;
    private javax.swing.JButton btnPOS;
    private javax.swing.JButton btnPrescription;
    private javax.swing.JButton btnSaleReceipt;
    private javax.swing.JButton jBtn0;
    private javax.swing.JButton jBtn1;
    private javax.swing.JButton jBtn2;
    private javax.swing.JButton jBtn3;
    private javax.swing.JButton jBtn4;
    private javax.swing.JButton jBtn5;
    private javax.swing.JButton jBtn6;
    private javax.swing.JButton jBtn7;
    private javax.swing.JButton jBtn8;
    private javax.swing.JButton jBtn9;
    private javax.swing.JButton jBtnClear;
    private javax.swing.JButton jBtnDecimal;
    private javax.swing.JButton jBtnExit;
    private javax.swing.JButton jBtnPay;
    private javax.swing.JButton jBtnPrint;
    private javax.swing.JButton jBtnRemove;
    private javax.swing.JButton jBtnReset;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton16;
    private javax.swing.JButton jButton17;
    private javax.swing.JButton jButton18;
    private javax.swing.JButton jButton19;
    private javax.swing.JButton jButton20;
    private javax.swing.JButton jButton21;
    private javax.swing.JButton jButton22;
    private javax.swing.JButton jButton23;
    private javax.swing.JButton jButton24;
    private javax.swing.JButton jButton26;
    private javax.swing.JButton jButton4;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel11;
    private javax.swing.JPanel jPanel12;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField jTxtBarcode;
    private javax.swing.JTextField jTxtChange;
    private javax.swing.JTextField jTxtDisplay;
    private javax.swing.JTextField jTxtSubTotal;
    private javax.swing.JTextField jTxtTax;
    private javax.swing.JTextField jTxtTotal;
    private javax.swing.JLabel lblWorkspace;
    private javax.swing.JPanel sidebarPanel;
    private javax.swing.JPanel topbarPanel;
    // End of variables declaration//GEN-END:variables

}
