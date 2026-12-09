package medistockGui;

import com.formdev.flatlaf.extras.FlatSVGIcon;
import java.awt.Color;
import java.awt.Dimension;
import javax.swing.JButton;
import javax.swing.SwingConstants;
import java.util.List;
import java.util.ArrayList;
import medistockModel.Medicine;
import medistockModel.MedicineData;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Rectangle;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JViewport;
import javax.swing.Scrollable;
import javax.swing.SwingUtilities;
import medistockFile.PrescriptionFileRepository;
import medistockModel.CartItem;
import medistockModel.PosCart;
import java.math.BigDecimal;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

public class PointofSaleFrame extends javax.swing.JFrame {
    private static final BigDecimal VAT_RATE = new BigDecimal("0.12");
    private static final Path SALES_FILE = Path.of("data", "sales.txt");
    private static final List<SaleRecord> SALES = new ArrayList<>();

    // Load saved sales before the dashboard or history reads them.
    static {
        try {
            loadSales();
        } catch (IOException exception) {
            throw new ExceptionInInitializerError(exception);
        }
    }

    public record SaleRecord(String receiptNo, String customer, String payment,
                             BigDecimal total, int itemCount, LocalDate saleDate) { }

    public static List<SaleRecord> getSales() {
        return List.copyOf(SALES);
    }

    // Read the pipe-separated sales file into the in-memory list.
    private static void loadSales() throws IOException {
        Files.createDirectories(SALES_FILE.getParent());
        if (Files.notExists(SALES_FILE)) {
            Files.createFile(SALES_FILE);
        }
        for (String line : Files.readAllLines(SALES_FILE, StandardCharsets.UTF_8)) {
            String[] fields = line.split("\\|", -1);
            if (fields.length != 6) {
                continue;
            }
            SALES.add(new SaleRecord(
                    decodeSaleField(fields[0]),
                    decodeSaleField(fields[1]),
                    decodeSaleField(fields[2]),
                    new BigDecimal(fields[3]),
                    Integer.parseInt(fields[4]),
                    LocalDate.parse(fields[5])));
        }
    }

    // Append one completed sale so earlier receipts remain unchanged.
    private static void saveSale(SaleRecord sale) throws IOException {
        String line = String.join("|",
                encodeSaleField(sale.receiptNo()),
                encodeSaleField(sale.customer()),
                encodeSaleField(sale.payment()),
                sale.total().toPlainString(),
                Integer.toString(sale.itemCount()),
                sale.saleDate().toString());
        Files.writeString(SALES_FILE, line + System.lineSeparator(),
                StandardCharsets.UTF_8, StandardOpenOption.CREATE,
                StandardOpenOption.APPEND);
    }

    // Store text fields safely when they contain separators or newlines.
    private static String encodeSaleField(String value) {
        return java.util.Base64.getUrlEncoder().withoutPadding()
                .encodeToString(value.getBytes(StandardCharsets.UTF_8));
    }

    private static String decodeSaleField(String value) {
        return new String(java.util.Base64.getUrlDecoder().decode(value),
                StandardCharsets.UTF_8);
    }

    private static final java.util.logging.Logger logger
            = java.util.logging.Logger.getLogger(PointofSaleFrame.class.getName());

    public PointofSaleFrame() {
        initComponents();
        setIconImage(new javax.swing.ImageIcon(getClass().getResource("/mediResources/MediStockLogo.png")).getImage());
        populateCategoryComboBox();
        searchBarPos.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent event) { loadMedicineCards(); }
            @Override
            public void removeUpdate(DocumentEvent event) { loadMedicineCards(); }
            @Override
            public void changedUpdate(DocumentEvent event) { loadMedicineCards(); }
        });
        
        //logic for username and role in topbar
        medistockModel.Account acc = MediStockMain.getSignedInAccount();
        if (acc != null) userName.setText(acc.getDisplayName());
        if (acc != null && ("ADMIN".equalsIgnoreCase(acc.getRole()) || "Administrator".equalsIgnoreCase(acc.getRole()))) userRole.setText("Administrator");
        else if (acc != null && ("PHARMACIST".equalsIgnoreCase(acc.getRole()) || "Pharmacist".equalsIgnoreCase(acc.getRole()) || "pharmacy".equalsIgnoreCase(acc.getUsername()))) userRole.setText("Pharmacist");
        else userRole.setText("Staff");
        productlistGrid.setLayout(new java.awt.GridLayout(0, 3, 8, 10));

        jScrollPane3.setViewportView(productlistGrid);
        jScrollPane3.setHorizontalScrollBarPolicy(
                javax.swing.JScrollPane.HORIZONTAL_SCROLLBAR_NEVER
        );

        jScrollPane3.setVerticalScrollBarPolicy(
                javax.swing.JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED
        );

        loadMedicineCards();
        setupCart();
        cashRecievedTxt.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                updatePaymentSummary();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                updatePaymentSummary();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                updatePaymentSummary();
            }
        });
        cbDiscountType.addActionListener(e -> refreshSummary());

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

        btnSaleReceipt.setIcon(new FlatSVGIcon("mediResources/rbtReceipt.svg", 20, 20));
    }

    //Opens the workspace for the signed-in user
    public PointofSaleFrame(String displayName) {
        this();
        if (displayName != null && !displayName.isBlank()) {
            setTitle("MediStock | " + displayName);
        }
    }


    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jPanel11 = new javax.swing.JPanel();
        sidebarPanel = new javax.swing.JPanel();
        btnDashboard = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        btnPOS = new javax.swing.JButton();
        btnPrescription = new javax.swing.JButton();
        btnSaleReceipt = new javax.swing.JButton();
        lblWorkspace = new javax.swing.JLabel();
        contentPanel = new javax.swing.JPanel();
        topbarPanel = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        userName = new javax.swing.JLabel();
        userRole = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        pnlWorkspace = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        jPanel4 = new javax.swing.JPanel();
        pnlMedCatalog = new javax.swing.JPanel();
        topBarCatalog = new javax.swing.JPanel();
        searchBarPos = new javax.swing.JTextField();
        categoryComboBox = new javax.swing.JComboBox<>();
        jLabel4 = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        jPanel5 = new javax.swing.JPanel();
        productlistGrid = new javax.swing.JPanel();
        jPanel7 = new javax.swing.JPanel();
        jPanel8 = new javax.swing.JPanel();
        jPanel13 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        cartPnl = new javax.swing.JPanel();
        jPanel9 = new javax.swing.JPanel();
        subtotalPOS = new javax.swing.JLabel();
        discountLbl = new javax.swing.JLabel();
        lblTotalDue = new javax.swing.JLabel();
        subtotalValue = new javax.swing.JLabel();
        discountAmountValue = new javax.swing.JLabel();
        totalDueValue = new javax.swing.JLabel();
        scrollCartItem = new javax.swing.JScrollPane();
        cartItem = new javax.swing.JPanel();
        jPanel10 = new javax.swing.JPanel();
        jLabel8 = new javax.swing.JLabel();
        lblTotalItem = new javax.swing.JLabel();
        jButton2 = new javax.swing.JButton();
        discountIdNo = new javax.swing.JTextField();
        customerNameTxFd = new javax.swing.JTextField();
        cbDiscountType = new javax.swing.JComboBox<>();
        prescriptioRequired = new javax.swing.JTextField();
        cbPaymentMethod = new javax.swing.JComboBox<>();
        cashRecievedTxt = new javax.swing.JTextField();
        jPanel12 = new javax.swing.JPanel();
        subtotalPOS3 = new javax.swing.JLabel();
        subtotalPOS2 = new javax.swing.JLabel();
        DiscountValue = new javax.swing.JLabel();
        changeValue = new javax.swing.JLabel();
        btnCompleteSale = new javax.swing.JButton();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();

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

        javax.swing.GroupLayout jPanel11Layout = new javax.swing.GroupLayout(jPanel11);
        jPanel11.setLayout(jPanel11Layout);
        jPanel11Layout.setHorizontalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );
        jPanel11Layout.setVerticalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(255, 255, 255));
        setMinimumSize(new java.awt.Dimension(900, 500));

        sidebarPanel.setBackground(new java.awt.Color(23, 53, 109));
        sidebarPanel.setPreferredSize(new java.awt.Dimension(160, 480));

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

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/mediResources/lblDashboardLogo.png"))); // NOI18N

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

        lblWorkspace.setFont(new java.awt.Font("Segoe UI Black", 1, 16)); // NOI18N
        lblWorkspace.setForeground(new java.awt.Color(255, 255, 255));
        lblWorkspace.setText("MAIN WORKSPACE");

        javax.swing.GroupLayout sidebarPanelLayout = new javax.swing.GroupLayout(sidebarPanel);
        sidebarPanel.setLayout(sidebarPanelLayout);
        sidebarPanelLayout.setHorizontalGroup(
            sidebarPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(sidebarPanelLayout.createSequentialGroup()
                .addComponent(jLabel3)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(sidebarPanelLayout.createSequentialGroup()
                .addGroup(sidebarPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(sidebarPanelLayout.createSequentialGroup()
                        .addGap(16, 16, 16)
                        .addGroup(sidebarPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnDashboard, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnPOS, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnSaleReceipt, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnPrescription, javax.swing.GroupLayout.PREFERRED_SIZE, 192, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(sidebarPanelLayout.createSequentialGroup()
                        .addGap(31, 31, 31)
                        .addComponent(lblWorkspace)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        sidebarPanelLayout.setVerticalGroup(
            sidebarPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(sidebarPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel3)
                .addGap(18, 18, 18)
                .addComponent(lblWorkspace)
                .addGap(1, 1, 1)
                .addComponent(btnDashboard, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(3, 3, 3)
                .addComponent(btnPOS, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(3, 3, 3)
                .addComponent(btnPrescription, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(3, 3, 3)
                .addComponent(btnSaleReceipt, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        contentPanel.setBackground(new java.awt.Color(244, 247, 251));
        contentPanel.setLayout(new java.awt.BorderLayout());

        topbarPanel.setBackground(new java.awt.Color(255, 255, 255));

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));

        userName.setText("Pharmacy Admin");

        userRole.setText("Administrator");

        jButton1.setBackground(new java.awt.Color(252, 5, 5));
        jButton1.setText("Sign Out");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(50, 50, 50)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(userName)
                    .addComponent(userRole))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 54, Short.MAX_VALUE)
                .addComponent(jButton1)
                .addGap(25, 25, 25))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addComponent(userName, javax.swing.GroupLayout.DEFAULT_SIZE, 17, Short.MAX_VALUE)
                .addGap(1, 1, 1)
                .addComponent(userRole, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jButton1)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jLabel2.setForeground(new java.awt.Color(109, 124, 144));
        jLabel2.setText("Pharmacy Operation /");

        jLabel5.setText("Point of Sale");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addComponent(jLabel2)
                .addGap(2, 2, 2)
                .addComponent(jLabel5)
                .addContainerGap(97, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(jLabel5))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout topbarPanelLayout = new javax.swing.GroupLayout(topbarPanel);
        topbarPanel.setLayout(topbarPanelLayout);
        topbarPanelLayout.setHorizontalGroup(
            topbarPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(topbarPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        topbarPanelLayout.setVerticalGroup(
            topbarPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(topbarPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        contentPanel.add(topbarPanel, java.awt.BorderLayout.PAGE_START);

        pnlWorkspace.setBackground(new java.awt.Color(244, 247, 251));
        pnlWorkspace.setAutoscrolls(true);

        jPanel4.setBackground(new java.awt.Color(244, 247, 251));

        pnlMedCatalog.setBackground(new java.awt.Color(255, 255, 255));

        topBarCatalog.setPreferredSize(new java.awt.Dimension(528, 196));

        categoryComboBox.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Analgesic", "Antibiotic", "Antidiabetic", "Antihistamine", "Cardiovascular", "Gastrointestinal", "Vitamin" }));
        categoryComboBox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                categoryComboBoxActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout topBarCatalogLayout = new javax.swing.GroupLayout(topBarCatalog);
        topBarCatalog.setLayout(topBarCatalogLayout);
        topBarCatalogLayout.setHorizontalGroup(
            topBarCatalogLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(topBarCatalogLayout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(searchBarPos, javax.swing.GroupLayout.PREFERRED_SIZE, 328, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(categoryComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(134, Short.MAX_VALUE))
        );
        topBarCatalogLayout.setVerticalGroup(
            topBarCatalogLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(topBarCatalogLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(topBarCatalogLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(searchBarPos)
                    .addComponent(categoryComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10))
        );

        jLabel4.setBackground(new java.awt.Color(24, 40, 61));
        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(24, 40, 61));
        jLabel4.setText("Medicine Catalog");

        jPanel5.setBackground(new java.awt.Color(255, 255, 255));

        productlistGrid.setBackground(new java.awt.Color(204, 204, 204));
        productlistGrid.setOpaque(false);
        productlistGrid.setLayout(new java.awt.GridLayout(0, 3, 20, 20));

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 176, Short.MAX_VALUE)
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 152, Short.MAX_VALUE)
        );

        productlistGrid.add(jPanel7);

        javax.swing.GroupLayout jPanel8Layout = new javax.swing.GroupLayout(jPanel8);
        jPanel8.setLayout(jPanel8Layout);
        jPanel8Layout.setHorizontalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 176, Short.MAX_VALUE)
        );
        jPanel8Layout.setVerticalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 152, Short.MAX_VALUE)
        );

        productlistGrid.add(jPanel8);

        javax.swing.GroupLayout jPanel13Layout = new javax.swing.GroupLayout(jPanel13);
        jPanel13.setLayout(jPanel13Layout);
        jPanel13Layout.setHorizontalGroup(
            jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 176, Short.MAX_VALUE)
        );
        jPanel13Layout.setVerticalGroup(
            jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 152, Short.MAX_VALUE)
        );

        productlistGrid.add(jPanel13);

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(productlistGrid, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel5Layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(productlistGrid, javax.swing.GroupLayout.PREFERRED_SIZE, 152, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        jScrollPane3.setViewportView(jPanel5);

        javax.swing.GroupLayout pnlMedCatalogLayout = new javax.swing.GroupLayout(pnlMedCatalog);
        pnlMedCatalog.setLayout(pnlMedCatalogLayout);
        pnlMedCatalogLayout.setHorizontalGroup(
            pnlMedCatalogLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlMedCatalogLayout.createSequentialGroup()
                .addComponent(topBarCatalog, javax.swing.GroupLayout.PREFERRED_SIZE, 653, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlMedCatalogLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel4)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(pnlMedCatalogLayout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 570, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        pnlMedCatalogLayout.setVerticalGroup(
            pnlMedCatalogLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlMedCatalogLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(5, 5, 5)
                .addComponent(topBarCatalog, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jLabel1.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(24, 40, 61));
        jLabel1.setText("Point of Sale");

        cartPnl.setBackground(new java.awt.Color(255, 255, 255));

        jPanel9.setPreferredSize(new java.awt.Dimension(329, 400));

        subtotalPOS.setBackground(new java.awt.Color(204, 204, 204));
        subtotalPOS.setText("Subtotal");

        discountLbl.setBackground(new java.awt.Color(204, 204, 204));
        discountLbl.setText("jLabel9");

        lblTotalDue.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        lblTotalDue.setForeground(new java.awt.Color(24, 40, 61));
        lblTotalDue.setText("Total due");
        lblTotalDue.setPreferredSize(new java.awt.Dimension(119, 45));
        lblTotalDue.setVerticalTextPosition(javax.swing.SwingConstants.TOP);

        subtotalValue.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        subtotalValue.setText("-0");

        discountAmountValue.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        discountAmountValue.setText("-0");

        totalDueValue.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        totalDueValue.setForeground(new java.awt.Color(24, 40, 61));
        totalDueValue.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        totalDueValue.setText("0.00");
        totalDueValue.setPreferredSize(new java.awt.Dimension(119, 45));
        totalDueValue.setVerticalTextPosition(javax.swing.SwingConstants.TOP);

        javax.swing.GroupLayout jPanel9Layout = new javax.swing.GroupLayout(jPanel9);
        jPanel9.setLayout(jPanel9Layout);
        jPanel9Layout.setHorizontalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel9Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(subtotalPOS)
                    .addComponent(lblTotalDue, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(discountLbl))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 107, Short.MAX_VALUE)
                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(subtotalValue)
                        .addComponent(discountAmountValue))
                    .addComponent(totalDueValue, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(14, 14, 14))
        );
        jPanel9Layout.setVerticalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel9Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(subtotalPOS)
                    .addComponent(subtotalValue))
                .addGap(5, 5, 5)
                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(discountLbl)
                    .addComponent(discountAmountValue))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTotalDue, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(totalDueValue, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        cartItem.setBackground(new java.awt.Color(255, 255, 255));
        cartItem.setPreferredSize(new java.awt.Dimension(351, 513));

        jPanel10.setPreferredSize(new java.awt.Dimension(355, 85));

        javax.swing.GroupLayout jPanel10Layout = new javax.swing.GroupLayout(jPanel10);
        jPanel10.setLayout(jPanel10Layout);
        jPanel10Layout.setHorizontalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 355, Short.MAX_VALUE)
        );
        jPanel10Layout.setVerticalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 65, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout cartItemLayout = new javax.swing.GroupLayout(cartItem);
        cartItem.setLayout(cartItemLayout);
        cartItemLayout.setHorizontalGroup(
            cartItemLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, cartItemLayout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(jPanel10, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        cartItemLayout.setVerticalGroup(
            cartItemLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(cartItemLayout.createSequentialGroup()
                .addComponent(jPanel10, javax.swing.GroupLayout.PREFERRED_SIZE, 65, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 448, Short.MAX_VALUE))
        );

        scrollCartItem.setViewportView(cartItem);

        jLabel8.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(24, 40, 61));
        jLabel8.setText("Current Sale");
        jLabel8.setPreferredSize(new java.awt.Dimension(119, 45));
        jLabel8.setVerticalTextPosition(javax.swing.SwingConstants.TOP);

        lblTotalItem.setText("2 items in the cart");

        jButton2.setFont(new java.awt.Font("Segoe UI Black", 0, 10)); // NOI18N
        jButton2.setForeground(new java.awt.Color(102, 102, 102));
        jButton2.setText("Clear cart");
        jButton2.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(204, 204, 204), 1, true));

        discountIdNo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                discountIdNoActionPerformed(evt);
            }
        });

        customerNameTxFd.setText("Walk-in-Customer");

        cbDiscountType.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "PWD(20%)", "Senior Citizen(20%)", " " }));

        prescriptioRequired.setText("Rx");
        prescriptioRequired.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                prescriptioRequiredActionPerformed(evt);
            }
        });

        cbPaymentMethod.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Cash", "GCash", "Maya", "Debit / Credit Card", "Bank tranfer" }));

        jPanel12.setBackground(new java.awt.Color(255, 255, 255));

        subtotalPOS3.setBackground(new java.awt.Color(204, 204, 204));
        subtotalPOS3.setText("Change");

        subtotalPOS2.setBackground(new java.awt.Color(204, 204, 204));
        subtotalPOS2.setText("Discount Amount");

        DiscountValue.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        DiscountValue.setText("-0");

        changeValue.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        changeValue.setText("-0");

        btnCompleteSale.setBackground(new java.awt.Color(40, 118, 210));
        btnCompleteSale.setFont(new java.awt.Font("Segoe UI Black", 0, 12)); // NOI18N
        btnCompleteSale.setForeground(new java.awt.Color(255, 255, 255));
        btnCompleteSale.setText("Complete Sale & Print Receipt");

        javax.swing.GroupLayout jPanel12Layout = new javax.swing.GroupLayout(jPanel12);
        jPanel12.setLayout(jPanel12Layout);
        jPanel12Layout.setHorizontalGroup(
            jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel12Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(subtotalPOS2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(subtotalPOS3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(DiscountValue)
                    .addComponent(changeValue))
                .addGap(14, 14, 14))
            .addGroup(jPanel12Layout.createSequentialGroup()
                .addGap(37, 37, 37)
                .addComponent(btnCompleteSale, javax.swing.GroupLayout.PREFERRED_SIZE, 283, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel12Layout.setVerticalGroup(
            jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel12Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(subtotalPOS2)
                    .addComponent(DiscountValue))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(subtotalPOS3)
                    .addComponent(changeValue))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnCompleteSale, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(12, 12, 12))
        );

        jLabel9.setText("Customer / patient name");

        jLabel10.setText("Discount type");

        jLabel11.setText("Senior / PWD ID no.");

        jLabel12.setText("Payment Method");

        jLabel13.setText("Prescription");

        jLabel14.setText("Cash received");

        javax.swing.GroupLayout cartPnlLayout = new javax.swing.GroupLayout(cartPnl);
        cartPnl.setLayout(cartPnlLayout);
        cartPnlLayout.setHorizontalGroup(
            cartPnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(cartPnlLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(cartPnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(cartPnlLayout.createSequentialGroup()
                        .addComponent(lblTotalItem)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(16, 16, 16))))
            .addComponent(jPanel12, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(cartPnlLayout.createSequentialGroup()
                .addGroup(cartPnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel9, javax.swing.GroupLayout.PREFERRED_SIZE, 368, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(scrollCartItem, javax.swing.GroupLayout.PREFERRED_SIZE, 368, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, cartPnlLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(cartPnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel14)
                    .addComponent(jLabel9)
                    .addGroup(cartPnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, cartPnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(customerNameTxFd, javax.swing.GroupLayout.PREFERRED_SIZE, 326, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(cartPnlLayout.createSequentialGroup()
                                .addComponent(prescriptioRequired, javax.swing.GroupLayout.PREFERRED_SIZE, 147, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(cbPaymentMethod, javax.swing.GroupLayout.PREFERRED_SIZE, 147, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, cartPnlLayout.createSequentialGroup()
                                .addGroup(cartPnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(cbDiscountType, javax.swing.GroupLayout.PREFERRED_SIZE, 147, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel10)
                                    .addComponent(jLabel13))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGroup(cartPnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel11)
                                    .addComponent(discountIdNo, javax.swing.GroupLayout.PREFERRED_SIZE, 147, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel12))))
                        .addComponent(cashRecievedTxt, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 326, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(20, 20, 20))
        );
        cartPnlLayout.setVerticalGroup(
            cartPnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(cartPnlLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(cartPnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(cartPnlLayout.createSequentialGroup()
                        .addGap(10, 10, 10)
                        .addComponent(lblTotalItem)))
                .addGap(8, 8, 8)
                .addComponent(scrollCartItem, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel9, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel9)
                .addGap(8, 8, 8)
                .addComponent(customerNameTxFd, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(7, 7, 7)
                .addGroup(cartPnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel10)
                    .addComponent(jLabel11))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(cartPnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cbDiscountType, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(discountIdNo, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(7, 7, 7)
                .addGroup(cartPnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel12)
                    .addComponent(jLabel13))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(cartPnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(prescriptioRequired, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cbPaymentMethod, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel14)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cashRecievedTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jPanel12, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addComponent(pnlMedCatalog, javax.swing.GroupLayout.PREFERRED_SIZE, 620, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(cartPnl, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(172, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pnlMedCatalog, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addComponent(cartPnl, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))))
        );

        jScrollPane2.setViewportView(jPanel4);

        javax.swing.GroupLayout pnlWorkspaceLayout = new javax.swing.GroupLayout(pnlWorkspace);
        pnlWorkspace.setLayout(pnlWorkspaceLayout);
        pnlWorkspaceLayout.setHorizontalGroup(
            pnlWorkspaceLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 1026, Short.MAX_VALUE)
        );
        pnlWorkspaceLayout.setVerticalGroup(
            pnlWorkspaceLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 604, Short.MAX_VALUE)
        );

        contentPanel.add(pnlWorkspace, java.awt.BorderLayout.CENTER);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(sidebarPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 218, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(contentPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(sidebarPanel, javax.swing.GroupLayout.DEFAULT_SIZE, 650, Short.MAX_VALUE)
            .addComponent(contentPanel, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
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
        Login loginFrame = new Login();
        loginFrame.setLocationRelativeTo(null);
        loginFrame.setVisible(true);
    }//GEN-LAST:event_jButton1ActionPerformed

    private void btnPOSActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPOSActionPerformed
    }//GEN-LAST:event_btnPOSActionPerformed

    private void btnPrescriptionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPrescriptionActionPerformed
        dispose();
        Prescription rx = new Prescription();
        rx.setLocationRelativeTo(null);
        rx.setVisible(true);
    }//GEN-LAST:event_btnPrescriptionActionPerformed

    private void btnSaleReceiptActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSaleReceiptActionPerformed
        dispose();
        SaleReceipt receipt = new SaleReceipt();
        receipt.setLocationRelativeTo(null);
        receipt.setVisible(true);
    }//GEN-LAST:event_btnSaleReceiptActionPerformed

    private void categoryComboBoxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_categoryComboBoxActionPerformed
        if (productlistGrid != null && searchBarPos != null) loadMedicineCards();
    }//GEN-LAST:event_categoryComboBoxActionPerformed

    private void discountIdNoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_discountIdNoActionPerformed

    }//GEN-LAST:event_discountIdNoActionPerformed

    private void prescriptioRequiredActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_prescriptioRequiredActionPerformed

    }//GEN-LAST:event_prescriptioRequiredActionPerformed

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new PointofSaleFrame().setVisible(true));
    }

    private JLabel emptyCartLabel;

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel DiscountValue;
    private javax.swing.JButton btnCompleteSale;
    private javax.swing.JButton btnDashboard;
    private javax.swing.JButton btnPOS;
    private javax.swing.JButton btnPrescription;
    private javax.swing.JButton btnSaleReceipt;
    private javax.swing.JPanel cartItem;
    private javax.swing.JPanel cartPnl;
    private javax.swing.JTextField cashRecievedTxt;
    private javax.swing.JComboBox<String> categoryComboBox;
    private javax.swing.JComboBox<String> cbDiscountType;
    private javax.swing.JComboBox<String> cbPaymentMethod;
    private javax.swing.JLabel changeValue;
    private javax.swing.JPanel contentPanel;
    private javax.swing.JTextField customerNameTxFd;
    private javax.swing.JLabel discountAmountValue;
    private javax.swing.JTextField discountIdNo;
    private javax.swing.JLabel discountLbl;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel11;
    private javax.swing.JPanel jPanel12;
    private javax.swing.JPanel jPanel13;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JLabel lblTotalDue;
    private javax.swing.JLabel lblTotalItem;
    private javax.swing.JLabel lblWorkspace;
    private javax.swing.JPanel pnlMedCatalog;
    private javax.swing.JPanel pnlWorkspace;
    private javax.swing.JTextField prescriptioRequired;
    private javax.swing.JPanel productlistGrid;
    private javax.swing.JScrollPane scrollCartItem;
    private javax.swing.JTextField searchBarPos;
    private javax.swing.JPanel sidebarPanel;
    private javax.swing.JLabel subtotalPOS;
    private javax.swing.JLabel subtotalPOS2;
    private javax.swing.JLabel subtotalPOS3;
    private javax.swing.JLabel subtotalValue;
    private javax.swing.JPanel topBarCatalog;
    private javax.swing.JPanel topbarPanel;
    private javax.swing.JLabel totalDueValue;
    private javax.swing.JLabel userName;
    private javax.swing.JLabel userRole;
    // End of variables declaration//GEN-END:variables

    private void loadMedicineCards() {
        productlistGrid.removeAll();

        String query = searchBarPos.getText().trim().toLowerCase(Locale.ROOT);
        Object selectedCategory = categoryComboBox.getSelectedItem();
        String category = selectedCategory == null ? "All categories" : selectedCategory.toString();
        List<Medicine> medicines = MedicineData.getDefaultMedicines();
        for (Medicine m : medicines) {
            boolean matchesSearch = query.isEmpty()
                    || m.getBrandName().toLowerCase(Locale.ROOT).contains(query)
                    || m.getGenericName().toLowerCase(Locale.ROOT).contains(query);
            boolean matchesCategory = category.equalsIgnoreCase("All categories")
                    || m.getCategory().equalsIgnoreCase(category);
            if (!matchesSearch || !matchesCategory) continue;
            medicineCard card = new medicineCard(m);
            card.setSelectionListner(this::addToCart);
            productlistGrid.add(card);
        }
        productlistGrid.revalidate();
        productlistGrid.repaint();
    }

    
    
 //Load the category into the categorybox   
    private void populateCategoryComboBox() {
        java.util.LinkedHashSet<String> categories = new java.util.LinkedHashSet<>();
        categories.add("All categories");
        for (Medicine medicine : MedicineData.getDefaultMedicines()) {
            if (medicine.getCategory() != null && !medicine.getCategory().isBlank()) {
                categories.add(medicine.getCategory().trim());
            }
        }
        categoryComboBox.setModel(new javax.swing.DefaultComboBoxModel<>(
                categories.toArray(new String[0])));
        categoryComboBox.setSelectedIndex(0);
    }

//All qty and total     
    private final PosCart cart = new PosCart();

    private final Map<CartItem, CartItemPanel> cartRows = new LinkedHashMap<>();

    private static final int CART_ROW_GAP = 6;

    private static final java.util.Set<String> BLOCKED_RX_STATUSES = java.util.Set.of(
            "EXPIRED", "CANCELLED", "CANCELED", "COMPLETED", "FULFILLED", "VOIDED");

    private static final class CartListPanel extends JPanel implements Scrollable {

        CartListPanel() {
            super(new BorderLayout());
        }
        //Pin @Override

        public java.awt.Dimension getPreferredScrollableViewportSize() {
            return getPreferredSize();
        }

        @Override
        public int getScrollableUnitIncrement(Rectangle visibleRect, int orientation, int direction) {
            return 16;
        }

        @Override
        public int getScrollableBlockIncrement(Rectangle visibleRect, int orientation, int direction) {
            return Math.max(16, visibleRect.height - 16);
        }

        @Override
        public boolean getScrollableTracksViewportWidth() {
            return true;
        }

        @Override
        public boolean getScrollableTracksViewportHeight() {
            return getParent() instanceof JViewport
                    && getParent().getHeight() > getPreferredSize().height;
        }
    }

    private void setupCart() {

        cartItem.removeAll();
        cartItem.setPreferredSize(null);
        cartItem.setLayout(new BoxLayout(cartItem, BoxLayout.Y_AXIS));

        CartListPanel cartHost = new CartListPanel();
        cartHost.setBackground(Color.WHITE);
        cartHost.add(cartItem, BorderLayout.NORTH);
        scrollCartItem.setViewportView(cartHost);
        scrollCartItem.getViewport().setBackground(Color.WHITE);
        scrollCartItem.setHorizontalScrollBarPolicy(javax.swing.JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollCartItem.getVerticalScrollBar().setUnitIncrement(16);

        emptyCartLabel = new JLabel("Cart is empty. Click a medicine to add it.");
        emptyCartLabel.setForeground(new Color(153, 153, 153));
        emptyCartLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        emptyCartLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 0, 0));

        jButton2.addActionListener(e -> clearCart());               // "Clear cart"
        btnCompleteSale.addActionListener(e -> completeSale());     // "Complete Sale & Print Receipt"

        refreshCart();
    }

    // Events coming from the UI
    //if medcard is clicked
    private void addToCart(Medicine medicine) {
        boolean isNewLine = cart.findByMedicineId(medicine.getMedicineId()) == null;
        CartItem line = cart.addMedicine(medicine);
        refreshCart();
        if (isNewLine) {
            scrollToCartRow(line);
        }
    }

    private CartItemPanel createCartRow(CartItem line) {
        return new CartItemPanel(line, new CartItemPanel.Listener() {
            @Override
            public void onQuantityChanged(CartItemPanel panel, CartItem item, int newQuantity) {

                if (cart.setQuantity(item, newQuantity) > 0) {
                    panel.refresh();
                    refreshSummary();
                }
            }

            @Override
            public void onRemoveRequested(CartItemPanel panel, CartItem item) {
                cart.removeItem(item);
                refreshCart();
            }
        });
    }

    private void clearCart() {
        if (cart.isEmpty()) {
            return;
        }
        int choice = JOptionPane.showConfirmDialog(this,
                "Remove all " + cart.getTotalItemCount() + " item(s) from the cart?",
                "Clear cart", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        if (choice == JOptionPane.YES_OPTION) {
            cart.clear();
            refreshCart();
        }
    }

    private void refreshCart() {
        cartRows.keySet().retainAll(new HashSet<>(cart.getItems()));

        cartItem.removeAll();
        if (cart.isEmpty()) {
            cartItem.add(emptyCartLabel);
        } else {
            for (CartItem line : cart.getItems()) {
                CartItemPanel row = cartRows.computeIfAbsent(line, this::createCartRow);
                row.refresh();
                row.setMaximumSize(new java.awt.Dimension(Integer.MAX_VALUE, row.getPreferredSize().height));
                cartItem.add(row);
                cartItem.add(Box.createVerticalStrut(CART_ROW_GAP));
            }
        }
        cartItem.revalidate();
        cartItem.repaint();

        refreshSummary();
    }

    //Discount and change
    // Senior/PWD prices are treated as VAT-exempt before the 20% discount.
    private boolean isSeniorOrPwd() {
        String type = String.valueOf(cbDiscountType.getSelectedItem());
        return type.startsWith("PWD") || type.startsWith("Senior");
    }

    // Extract the VAT-exclusive amount from the VAT-inclusive shelf prices.
    private BigDecimal getVatExemptSales() {
        if (!isSeniorOrPwd()) {
            return BigDecimal.ZERO;
        }
        return cart.getSubtotal().divide(BigDecimal.ONE.add(VAT_RATE), 2,
                java.math.RoundingMode.HALF_UP);
    }

    private BigDecimal getDiscountAmount() {
        if (!isSeniorOrPwd()) {
            return BigDecimal.ZERO;
        }
        return getVatExemptSales().multiply(new BigDecimal("0.20"))
                .setScale(2, java.math.RoundingMode.HALF_UP);
    }

    private BigDecimal getDiscountedTotal() {
        BigDecimal amountBeforeDiscount = isSeniorOrPwd()
                ? getVatExemptSales() : cart.getSubtotal();
        return amountBeforeDiscount.subtract(getDiscountAmount());
    }

    // Extract VAT from VAT-inclusive prices after any regular discount.
    private BigDecimal getVatAmount() {
        if (isSeniorOrPwd()) {
            return BigDecimal.ZERO;
        }
        return getDiscountedTotal().subtract(getVatableSales());
    }

    private BigDecimal getVatableSales() {
        if (isSeniorOrPwd()) {
            return BigDecimal.ZERO;
        }
        return getDiscountedTotal().divide(BigDecimal.ONE.add(VAT_RATE), 2,
                java.math.RoundingMode.HALF_UP);
    }

    // Prices already include VAT, so tax is not added a second time.
    private BigDecimal getTotalDue() {
        return getDiscountedTotal();
    }

    private BigDecimal getCashReceived() {
        try {
            return new BigDecimal(cashRecievedTxt.getText().trim());
        } catch (NumberFormatException ex) {
            return null;
        }
    }

    private void updatePaymentSummary() {
        String discount = CartItemPanel.formatPeso(getDiscountAmount());
        discountAmountValue.setText(discount);
        DiscountValue.setText(discount);

        BigDecimal cashReceived = getCashReceived();
        BigDecimal change = cashReceived == null
                ? BigDecimal.ZERO
                : cashReceived.subtract(getTotalDue()).max(BigDecimal.ZERO);
        changeValue.setText(CartItemPanel.formatPeso(change));
    }

    private void refreshSummary() {
        int units = cart.getTotalItemCount();
        int rxLines = cart.getPrescriptionItemCount();

        String text = units + (units == 1 ? " item" : " items") + " in the cart";
        if (rxLines > 0) {
            text += "  |  " + rxLines + " Rx";
        }
        lblTotalItem.setText(text);
        subtotalValue.setText(CartItemPanel.formatPeso(cart.getSubtotal()));
        totalDueValue.setText(CartItemPanel.formatPeso(getTotalDue()));
        updatePaymentSummary();
    }

    private void scrollToCartRow(CartItem line) {
        CartItemPanel row = cartRows.get(line);
        if (row != null) {
            SwingUtilities.invokeLater(() -> cartItem.scrollRectToVisible(row.getBounds()));
        }
    }

    // Checkout
    private void completeSale() {
        if (cart.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "The cart is empty. Click a medicine to add it first.",
                    "Nothing to check out", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        if (!verifyPrescriptions()) {
            return; // the cart is left exactly as it was
        }
        proceedToCheckout();
    }

    //Asking prescriptionID
    private boolean verifyPrescriptions() {
        List<CartItem> pending = cart.getUnverifiedPrescriptionItems();
        if (pending.isEmpty()) {
            return true;
        }

        PrescriptionFileRepository repository;
        try {
            repository = new PrescriptionFileRepository();
        } catch (IllegalStateException ex) {
            JOptionPane.showMessageDialog(this,
                    "Prescription records could not be opened.\n" + ex.getMessage(),
                    "Prescription verification", JOptionPane.ERROR_MESSAGE);
            return false;
        }

        for (CartItem line : pending) {
            if (!verifyPrescriptionLine(repository, line)) {
                return false;
            }
        }
        return true;
    }

    private boolean verifyPrescriptionLine(PrescriptionFileRepository repository, CartItem line) {
        // The "Rx" text field is only used as a starting value, never overwritten.
        String suggestion = prescriptioRequired.getText().trim();
        if (suggestion.equalsIgnoreCase("Rx")) {
            suggestion = "";
        }

        String message = "Prescription required for " + line.getMedicine().getDisplayName()
                + " (quantity " + line.getQuantity() + ").\nEnter the prescription ID:";

        while (true) {
            Object answer = JOptionPane.showInputDialog(this, message, "Prescription verification",
                    JOptionPane.QUESTION_MESSAGE, null, null, suggestion);
            if (answer == null) {
                return false; // cancelled
            }
            String id = answer.toString().trim();
            String problem = findPrescriptionProblem(repository, id, line);
            if (problem == null) {
                line.markPrescriptionVerified(id);
                CartItemPanel row = cartRows.get(line);
                if (row != null) {
                    row.refresh();
                }
                return true;
            }
            message = problem + "\n\nEnter a valid prescription ID for "
                    + line.getMedicine().getDisplayName() + ":";
            suggestion = id;
        }
    }

    // Returns why the prescription cannot cover this cart line, or null if it can. 
    private String findPrescriptionProblem(PrescriptionFileRepository repository, String id, CartItem line) {
        if (id.isEmpty()) {
            return "A prescription ID is required.";
        }

        Optional<medistockModel.Prescription> found;
        try {
            found = repository.findById(id);
        } catch (IOException | RuntimeException ex) {
            return "Prescription records could not be read: " + ex.getMessage();
        }
        if (found.isEmpty()) {
            return "No prescription with ID \"" + id + "\" was found.";
        }

        medistockModel.Prescription rx = found.get();
        Medicine medicine = line.getMedicine();

        String status = rx.getStatus() == null ? "" : rx.getStatus().trim();
        if (BLOCKED_RX_STATUSES.contains(status.toUpperCase(Locale.ROOT))) {
            return "Prescription " + rx.getPrescriptionId() + " is " + status.toLowerCase(Locale.ROOT) + ".";
        }

        // Expiry is checked only when it is stored as yyyy-MM-dd.
        if (rx.getExpiryDate() != null) {
            try {
                if (LocalDate.parse(rx.getExpiryDate().trim()).isBefore(LocalDate.now())) {
                    return "Prescription " + rx.getPrescriptionId() + " expired on " + rx.getExpiryDate().trim() + ".";
                }
            } catch (DateTimeParseException ignored) {
                // Unknown date format: skip the expiry check.
            }
        }

        String prescribed = rx.getMedicineName() == null ? "" : rx.getMedicineName().trim().toLowerCase(Locale.ROOT);
        boolean sameMedicine = !prescribed.isEmpty()
                && (prescribed.contains(medicine.getBrandName().toLowerCase(Locale.ROOT))
                || prescribed.contains(medicine.getGenericName().toLowerCase(Locale.ROOT)));
        if (!sameMedicine) {
            return "Prescription " + rx.getPrescriptionId() + " is for \"" + rx.getMedicineName()
                    + "\", not " + medicine.getDisplayName() + ".";
        }

        if (rx.getRemainingQuantity() < line.getQuantity()) {
            return "Prescription " + rx.getPrescriptionId() + " has only " + rx.getRemainingQuantity()
                    + " unit(s) left, but the cart has " + line.getQuantity() + ".";
        }
        return null;
    }

    //Cart is non-empty and every Rx line is verified. Opens the receipt screen.
    private void proceedToCheckout() {
        BigDecimal discount = getDiscountAmount();
        if (discount.signum() > 0 && discountIdNo.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Enter the Senior/PWD ID number to apply the discount.",
                    "Discount ID required", JOptionPane.ERROR_MESSAGE);
            discountIdNo.requestFocusInWindow();
            return;
        }

        BigDecimal cashReceived = getCashReceived();
        if (cashReceived == null) {
            JOptionPane.showMessageDialog(this,
                    "Enter a valid amount received.",
                    "Invalid payment amount", JOptionPane.ERROR_MESSAGE);
            return;
        }

        BigDecimal taxableSales = getVatableSales();
        BigDecimal vatAmount = getVatAmount();
        BigDecimal vatExemptSales = getVatExemptSales();
        BigDecimal total = getTotalDue();
        if (cashReceived.compareTo(total) < 0) {
            JOptionPane.showMessageDialog(this,
                    "Amount received is less than the total due.",
                    "Insufficient payment", JOptionPane.ERROR_MESSAGE);
            return;
        }
// Get customer name
        String customer = customerNameTxFd.getText().trim();

        if (customer.isEmpty()) {
            customer = "Walk-in Customer";
        }

// Get payment method
        String payment
                = String.valueOf(cbPaymentMethod.getSelectedItem());

// Generate receipt number
        String receiptNo
                = "R-" + System.currentTimeMillis();

        // Write to disk before updating the in-memory sales list.
        SaleRecord sale = new SaleRecord(receiptNo, customer, payment, total,
                cart.getTotalItemCount(), LocalDate.now());
        try {
            saveSale(sale);
        } catch (IOException exception) {
            JOptionPane.showMessageDialog(this,
                    "Could not save the sale. The receipt was not completed.",
                    "Save error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        SALES.add(sale);
        
        printReceipt receipt = new printReceipt();
        receipt.setSaleData(cart, receiptNo, customer,
                String.valueOf(cbPaymentMethod.getSelectedItem()),
                cashReceived, discount, total, taxableSales, vatAmount,
                vatExemptSales);
        receipt.setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        receipt.setLocationRelativeTo(this);
        receipt.setVisible(true);
    }
}
