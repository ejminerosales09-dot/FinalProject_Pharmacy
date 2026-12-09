  
                                                                                                     
                                                                                            
   
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */

package medistockGui;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import medistockModel.PosCart;

   
  
               
public class printReceipt extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(printReceipt.class.getName());

       
                                    
       
 
    public printReceipt() {
        initComponents();
        setIconImage(new javax.swing.ImageIcon(getClass().getResource("/mediResources/MediStockLogo.png")).getImage());
    }
                                                             
    public void setSaleData(
        PosCart cart,
        String receiptNo,
        String customerName,
        String paymentMethodText,
        BigDecimal cashReceived,
        BigDecimal discountAmount,
        BigDecimal total,
        BigDecimal vatableSales,
        BigDecimal vatAmount,
        BigDecimal vatExemptSales) {

    lblCustomer.setText(customerName);
    lblDate.setText(LocalDateTime.now()
            .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")));
    lblReceiptNo.setText("Receipt: " + receiptNo);
    lblCashier.setText("Cashier");

    StringBuilder itemLines = new StringBuilder();
    for (var item : cart.getItems()) {
        itemLines.append(item.getMedicine().getDisplayName())
                .append("  x").append(item.getQuantity())
                .append("  ₱").append(item.getLineTotal())
                .append("\n");
    }
    
    
    jTextArea1.setText(itemLines.toString());
    BigDecimal subtotal = cart.getSubtotal();
    BigDecimal change = cashReceived.subtract(total);

    receiptSubTotal.setText("₱" + subtotal);
    receiptDiscountValue.setText("₱" + discountAmount);
    receiptTotalValue1.setText("₱" + total);
    vatableSalesValue.setText("₱" + vatableSales);
    vatAmountValue.setText("₱" + vatAmount);
    vatExemptSalesValue.setText("₱" + vatExemptSales);
    zeroRatedSalesValue.setText("₱0.00");

    paymentMethod.setText(paymentMethodText);
    cashReceivedValue.setText("₱" + cashReceived);
    changeValue.setText("₱" + change);
}                                  
       
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        printScrollPane = new javax.swing.JScrollPane();
        pnlReceiptPaper = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        lblStoreAddress = new javax.swing.JLabel();
        lblContact = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        lblDoubleLineSeparator1 = new javax.swing.JLabel();
        jPanel9 = new javax.swing.JPanel();
        lblReceiptNo = new javax.swing.JLabel();
        lblDate = new javax.swing.JLabel();
        lblCashier = new javax.swing.JLabel();
        lblCustomer = new javax.swing.JLabel();
        jTextArea1 = new javax.swing.JTextArea();
        jPanel4 = new javax.swing.JPanel();
        lblDoubleLineSeparator4 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        lblReceiptSubtotal = new javax.swing.JLabel();
        lblReceiptDiscount = new javax.swing.JLabel();
        lblReceiptTotal = new javax.swing.JLabel();
        receiptDiscountValue = new javax.swing.JLabel();
        receiptTotalValue1 = new javax.swing.JLabel();
        receiptSubTotal = new javax.swing.JLabel();
        jPanel5 = new javax.swing.JPanel();
        lblPaymentReceipt = new javax.swing.JLabel();
        lblCashReceivedReceipt = new javax.swing.JLabel();
        lblChangeReceipt = new javax.swing.JLabel();
        paymentMethod = new javax.swing.JLabel();
        cashReceivedValue = new javax.swing.JLabel();
        changeValue = new javax.swing.JLabel();
        jPanel6 = new javax.swing.JPanel();
        jPanel7 = new javax.swing.JPanel();
        lblDoubleLineSeparator5 = new javax.swing.JLabel();
        jPanel8 = new javax.swing.JPanel();
        lblDoubleLineSeparator6 = new javax.swing.JLabel();
        lblDoubleLineSeparator7 = new javax.swing.JLabel();
        lblCashReceivedReceipt2 = new javax.swing.JLabel();
        lblCashReceivedReceipt1 = new javax.swing.JLabel();
        jPanel10 = new javax.swing.JPanel();
        lblDoubleLineSeparator8 = new javax.swing.JLabel();
        vatable = new javax.swing.JLabel();
        vatAmount = new javax.swing.JLabel();
        vatExemptSales = new javax.swing.JLabel();
        zeroRatedSales = new javax.swing.JLabel();
        vatAmountValue = new javax.swing.JLabel();
        vatableSalesValue = new javax.swing.JLabel();
        vatExemptSalesValue = new javax.swing.JLabel();
        zeroRatedSalesValue = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        printScrollPane.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        printScrollPane.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);

        pnlReceiptPaper.setBackground(new java.awt.Color(255, 255, 255));
        pnlReceiptPaper.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        pnlReceiptPaper.setLayout(new java.awt.CardLayout());

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(new javax.swing.BoxLayout(jPanel1, javax.swing.BoxLayout.PAGE_AXIS));

        jLabel2.setFont(new java.awt.Font("SansSerif", 1, 15)); // NOI18N
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setText("MEDISTOCK PHARMACY");
        jLabel2.setAlignmentX(0.5F);
        jLabel2.setPreferredSize(new java.awt.Dimension(180, 10));
        jPanel1.add(jLabel2);

        lblStoreAddress.setFont(new java.awt.Font("Monospaced", 0, 10)); // NOI18N
        lblStoreAddress.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblStoreAddress.setText("Kalibo, Aklan, Philippines");
        lblStoreAddress.setAlignmentX(0.5F);
        jPanel1.add(lblStoreAddress);

        lblContact.setFont(new java.awt.Font("Monospaced", 0, 10)); // NOI18N
        lblContact.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblContact.setText("Tel: (02) 8424-2344");
        lblContact.setAlignmentX(0.5F);
        lblContact.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jPanel1.add(lblContact);

        jLabel3.setFont(new java.awt.Font("Monospaced", 0, 10)); // NOI18N
        jLabel3.setText("OFFICIAL SALES RECEIPT");
        jLabel3.setAlignmentX(0.5F);
        jPanel1.add(jLabel3);

        jSeparator1.setBackground(new java.awt.Color(255, 255, 255));
        jSeparator1.setForeground(new java.awt.Color(255, 255, 255));
        jPanel1.add(jSeparator1);

        lblDoubleLineSeparator1.setForeground(new java.awt.Color(153, 153, 153));
        lblDoubleLineSeparator1.setText("---------------------------------------------------------------");
        lblDoubleLineSeparator1.setAlignmentX(0.5F);
        jPanel1.add(lblDoubleLineSeparator1);

        jPanel9.setBackground(new java.awt.Color(255, 255, 255));
        jPanel9.setLayout(new javax.swing.BoxLayout(jPanel9, javax.swing.BoxLayout.PAGE_AXIS));
        jPanel1.add(jPanel9);

        lblReceiptNo.setFont(new java.awt.Font("Monospaced", 0, 12)); // NOI18N
        lblReceiptNo.setText("Receipt no.");

        lblDate.setFont(new java.awt.Font("Monospaced", 0, 12)); // NOI18N
        lblDate.setText("Date:");

        lblCashier.setFont(new java.awt.Font("Monospaced", 0, 12)); // NOI18N
        lblCashier.setText("Cashier;");

        lblCustomer.setFont(new java.awt.Font("Monospaced", 0, 12)); // NOI18N
        lblCustomer.setText("Customer:");

        jTextArea1.setEditable(false);
        jTextArea1.setColumns(20);
        jTextArea1.setFont(new java.awt.Font("SansSerif", 0, 12)); // NOI18N
        jTextArea1.setRows(5);
        jTextArea1.setWrapStyleWord(true);
        jTextArea1.setOpaque(false);

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));
        jPanel4.setLayout(new javax.swing.BoxLayout(jPanel4, javax.swing.BoxLayout.PAGE_AXIS));

        lblDoubleLineSeparator4.setBackground(new java.awt.Color(255, 255, 255));
        lblDoubleLineSeparator4.setForeground(new java.awt.Color(153, 153, 153));
        lblDoubleLineSeparator4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblDoubleLineSeparator4.setText("---------------------------------------------------------------");
        lblDoubleLineSeparator4.setAlignmentX(0.5F);
        jPanel4.add(lblDoubleLineSeparator4);

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));

        lblReceiptSubtotal.setFont(new java.awt.Font("Monospaced", 0, 12)); // NOI18N
        lblReceiptSubtotal.setText("Subtotal");

        lblReceiptDiscount.setFont(new java.awt.Font("Monospaced", 0, 12)); // NOI18N
        lblReceiptDiscount.setText("Discount");

        lblReceiptTotal.setFont(new java.awt.Font("SansSerif", 1, 15)); // NOI18N
        lblReceiptTotal.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblReceiptTotal.setText("Total");
        lblReceiptTotal.setAlignmentX(0.5F);
        lblReceiptTotal.setPreferredSize(new java.awt.Dimension(180, 10));

        receiptDiscountValue.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        receiptDiscountValue.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        receiptDiscountValue.setText("Total");
        receiptDiscountValue.setAlignmentX(0.5F);
        receiptDiscountValue.setPreferredSize(new java.awt.Dimension(180, 10));

        receiptTotalValue1.setFont(new java.awt.Font("SansSerif", 1, 15)); // NOI18N
        receiptTotalValue1.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        receiptTotalValue1.setText("Total");
        receiptTotalValue1.setAlignmentX(0.5F);
        receiptTotalValue1.setPreferredSize(new java.awt.Dimension(180, 10));

        receiptSubTotal.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        receiptSubTotal.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        receiptSubTotal.setText("Total");
        receiptSubTotal.setAlignmentX(0.5F);
        receiptSubTotal.setPreferredSize(new java.awt.Dimension(180, 10));

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(lblReceiptSubtotal, javax.swing.GroupLayout.DEFAULT_SIZE, 91, Short.MAX_VALUE)
                    .addComponent(lblReceiptDiscount, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblReceiptTotal, javax.swing.GroupLayout.PREFERRED_SIZE, 1, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(receiptDiscountValue, javax.swing.GroupLayout.DEFAULT_SIZE, 54, Short.MAX_VALUE)
                    .addComponent(receiptSubTotal, javax.swing.GroupLayout.PREFERRED_SIZE, 1, Short.MAX_VALUE)
                    .addComponent(receiptTotalValue1, javax.swing.GroupLayout.PREFERRED_SIZE, 1, Short.MAX_VALUE))
                .addContainerGap())
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblReceiptSubtotal)
                    .addComponent(receiptSubTotal, javax.swing.GroupLayout.PREFERRED_SIZE, 18, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(2, 2, 2)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblReceiptDiscount)
                    .addComponent(receiptDiscountValue, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblReceiptTotal, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(receiptTotalValue1, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel5.setBackground(new java.awt.Color(255, 255, 255));

        lblPaymentReceipt.setFont(new java.awt.Font("Monospaced", 0, 12)); // NOI18N
        lblPaymentReceipt.setText("Payment");

        lblCashReceivedReceipt.setFont(new java.awt.Font("Monospaced", 0, 12)); // NOI18N
        lblCashReceivedReceipt.setText("Cash received");

        lblChangeReceipt.setFont(new java.awt.Font("Monospaced", 0, 12)); // NOI18N
        lblChangeReceipt.setText("Change");

        paymentMethod.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        paymentMethod.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        paymentMethod.setText("Total");
        paymentMethod.setAlignmentX(0.5F);
        paymentMethod.setPreferredSize(new java.awt.Dimension(180, 10));

        cashReceivedValue.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        cashReceivedValue.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        cashReceivedValue.setText("Total");
        cashReceivedValue.setAlignmentX(0.5F);
        cashReceivedValue.setPreferredSize(new java.awt.Dimension(180, 10));

        changeValue.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        changeValue.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        changeValue.setText("Total");
        changeValue.setAlignmentX(0.5F);
        changeValue.setPreferredSize(new java.awt.Dimension(180, 10));

        jPanel6.setBackground(new java.awt.Color(255, 255, 255));
        jPanel6.setLayout(new javax.swing.BoxLayout(jPanel6, javax.swing.BoxLayout.PAGE_AXIS));

        jPanel7.setBackground(new java.awt.Color(255, 255, 255));
        jPanel7.setLayout(new javax.swing.BoxLayout(jPanel7, javax.swing.BoxLayout.PAGE_AXIS));

        lblDoubleLineSeparator5.setBackground(new java.awt.Color(255, 255, 255));
        lblDoubleLineSeparator5.setForeground(new java.awt.Color(153, 153, 153));
        lblDoubleLineSeparator5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblDoubleLineSeparator5.setText("---------------------------------------------------------------");
        lblDoubleLineSeparator5.setAlignmentX(0.5F);
        jPanel7.add(lblDoubleLineSeparator5);

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblPaymentReceipt, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblCashReceivedReceipt, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblChangeReceipt, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(paymentMethod, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel5Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(cashReceivedValue, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(changeValue, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addContainerGap())
            .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(jPanel6, javax.swing.GroupLayout.DEFAULT_SIZE, 377, Short.MAX_VALUE))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblPaymentReceipt)
                    .addComponent(paymentMethod, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(0, 0, 0)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblCashReceivedReceipt)
                    .addComponent(cashReceivedValue, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(0, 0, 0)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblChangeReceipt)
                    .addComponent(changeValue, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(0, 0, 0)
                .addComponent(jPanel7, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(15, Short.MAX_VALUE))
            .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel5Layout.createSequentialGroup()
                    .addGap(55, 55, 55)
                    .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(40, Short.MAX_VALUE)))
        );

        jPanel8.setBackground(new java.awt.Color(255, 255, 255));
        jPanel8.setLayout(new javax.swing.BoxLayout(jPanel8, javax.swing.BoxLayout.PAGE_AXIS));

        lblDoubleLineSeparator6.setBackground(new java.awt.Color(255, 255, 255));
        lblDoubleLineSeparator6.setForeground(new java.awt.Color(153, 153, 153));
        lblDoubleLineSeparator6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblDoubleLineSeparator6.setText("---------------------------------------------------------------");
        lblDoubleLineSeparator6.setAlignmentX(0.5F);
        jPanel8.add(lblDoubleLineSeparator6);

        lblDoubleLineSeparator7.setBackground(new java.awt.Color(255, 255, 255));
        lblDoubleLineSeparator7.setForeground(new java.awt.Color(153, 153, 153));
        lblDoubleLineSeparator7.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblDoubleLineSeparator7.setText("---------------------------------------------------------------");
        lblDoubleLineSeparator7.setAlignmentX(0.5F);

        lblCashReceivedReceipt2.setFont(new java.awt.Font("Monospaced", 0, 12)); // NOI18N
        lblCashReceivedReceipt2.setText("Please keep this receipt.");

        lblCashReceivedReceipt1.setFont(new java.awt.Font("Monospaced", 0, 12)); // NOI18N
        lblCashReceivedReceipt1.setText("Thank you for your purchase!");

        jPanel10.setBackground(new java.awt.Color(255, 255, 255));
        jPanel10.setLayout(new javax.swing.BoxLayout(jPanel10, javax.swing.BoxLayout.PAGE_AXIS));

        lblDoubleLineSeparator8.setBackground(new java.awt.Color(255, 255, 255));
        lblDoubleLineSeparator8.setForeground(new java.awt.Color(153, 153, 153));
        lblDoubleLineSeparator8.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblDoubleLineSeparator8.setText("---------------------------------------------------------------");
        lblDoubleLineSeparator8.setAlignmentX(0.5F);
        jPanel10.add(lblDoubleLineSeparator8);

        vatable.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        vatable.setText("VATABLE SALES");

        vatAmount.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        vatAmount.setText("12% VAT");

        vatExemptSales.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        vatExemptSales.setText("VAT-EXEMPT SALES");

        zeroRatedSales.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        zeroRatedSales.setText("ZERO-RATED SALES");

        vatAmountValue.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        vatAmountValue.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        vatAmountValue.setText("0");
        vatAmountValue.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);

        vatableSalesValue.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        vatableSalesValue.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        vatableSalesValue.setText("0");
        vatableSalesValue.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);

        vatExemptSalesValue.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        vatExemptSalesValue.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        vatExemptSalesValue.setText("0");
        vatExemptSalesValue.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);

        zeroRatedSalesValue.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        zeroRatedSalesValue.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        zeroRatedSalesValue.setText("0");
        zeroRatedSalesValue.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jTextArea1)
            .addComponent(jPanel4, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(10, 10, 10)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblCustomer)
                            .addComponent(lblCashier)
                            .addComponent(lblDate)
                            .addComponent(lblReceiptNo)))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(31, 31, 31)
                        .addComponent(lblDoubleLineSeparator7)))
                .addGap(0, 0, Short.MAX_VALUE))
            .addComponent(jPanel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jPanel10, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(vatAmount)
                            .addComponent(vatExemptSales)))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(vatable))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(96, 96, 96)
                        .addComponent(lblCashReceivedReceipt2))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(85, 85, 85)
                        .addComponent(lblCashReceivedReceipt1))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(zeroRatedSales)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(vatExemptSalesValue, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(zeroRatedSalesValue, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(vatableSalesValue, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(vatAmountValue, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(17, 17, 17))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 88, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(lblReceiptNo)
                .addGap(2, 2, 2)
                .addComponent(lblDate)
                .addGap(2, 2, 2)
                .addComponent(lblCashier)
                .addGap(2, 2, 2)
                .addComponent(lblCustomer, javax.swing.GroupLayout.PREFERRED_SIZE, 14, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblDoubleLineSeparator7)
                .addGap(0, 0, 0)
                .addComponent(jTextArea1, javax.swing.GroupLayout.PREFERRED_SIZE, 97, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(jPanel8, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(vatable)
                    .addComponent(vatableSalesValue))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(vatAmount)
                    .addComponent(vatAmountValue))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(vatExemptSales)
                    .addComponent(vatExemptSalesValue))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(zeroRatedSales)
                    .addComponent(zeroRatedSalesValue))
                .addGap(0, 5, Short.MAX_VALUE)
                .addComponent(jPanel10, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblCashReceivedReceipt1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblCashReceivedReceipt2)
                .addContainerGap())
        );

        pnlReceiptPaper.add(jPanel2, "card3");

        printScrollPane.setViewportView(pnlReceiptPaper);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(printScrollPane)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(printScrollPane, javax.swing.GroupLayout.DEFAULT_SIZE, 651, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

       
                                             
       
    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
                                          
        
                                                                                                     
                                                                                                    
           
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        

                                         
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new printReceipt().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel cashReceivedValue;
    private javax.swing.JLabel changeValue;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JTextArea jTextArea1;
    private javax.swing.JLabel lblCashReceivedReceipt;
    private javax.swing.JLabel lblCashReceivedReceipt1;
    private javax.swing.JLabel lblCashReceivedReceipt2;
    private javax.swing.JLabel lblCashier;
    private javax.swing.JLabel lblChangeReceipt;
    private javax.swing.JLabel lblContact;
    private javax.swing.JLabel lblCustomer;
    private javax.swing.JLabel lblDate;
    private javax.swing.JLabel lblDoubleLineSeparator1;
    private javax.swing.JLabel lblDoubleLineSeparator4;
    private javax.swing.JLabel lblDoubleLineSeparator5;
    private javax.swing.JLabel lblDoubleLineSeparator6;
    private javax.swing.JLabel lblDoubleLineSeparator7;
    private javax.swing.JLabel lblDoubleLineSeparator8;
    private javax.swing.JLabel lblPaymentReceipt;
    private javax.swing.JLabel lblReceiptDiscount;
    private javax.swing.JLabel lblReceiptNo;
    private javax.swing.JLabel lblReceiptSubtotal;
    private javax.swing.JLabel lblReceiptTotal;
    private javax.swing.JLabel lblStoreAddress;
    private javax.swing.JLabel paymentMethod;
    private javax.swing.JPanel pnlReceiptPaper;
    private javax.swing.JScrollPane printScrollPane;
    private javax.swing.JLabel receiptDiscountValue;
    private javax.swing.JLabel receiptSubTotal;
    private javax.swing.JLabel receiptTotalValue1;
    private javax.swing.JLabel vatAmount;
    private javax.swing.JLabel vatAmountValue;
    private javax.swing.JLabel vatExemptSales;
    private javax.swing.JLabel vatExemptSalesValue;
    private javax.swing.JLabel vatable;
    private javax.swing.JLabel vatableSalesValue;
    private javax.swing.JLabel zeroRatedSales;
    private javax.swing.JLabel zeroRatedSalesValue;
    // End of variables declaration//GEN-END:variables
}
