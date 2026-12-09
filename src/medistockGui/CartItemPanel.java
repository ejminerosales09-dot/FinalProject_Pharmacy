  
                                                                                                     

package medistockGui;

import java.awt.Color;
import java.awt.Font;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import javax.swing.JFormattedTextField;
import javax.swing.JSpinner;
import javax.swing.SpinnerNumberModel;
import javax.swing.text.DefaultFormatter;
import medistockModel.CartItem;
import medistockModel.Medicine;


public class CartItemPanel extends javax.swing.JPanel {
    
    
    public interface Listener{
        void onQuantityChanged(CartItemPanel panel, CartItem item, int newQuantity);
        void onRemoveRequested(CartItemPanel panel, CartItem item);
    }

    private static final Color RX_PENDING_COLOR = new Color(192, 57, 43);
    private static final Color RX_VERIFIED_COLOR = new Color(30, 130, 76);
    private static final Color NORMAL_DETAIL_COLOR = new Color(102, 102, 102);   
    
    private CartItem item;
    private Listener listener;
    
    private boolean updatingFromModel;

                                     
    public CartItemPanel() {
        initComponents();
        configureQuantitySpinner();
    }
    public CartItemPanel(CartItem item, Listener listener){
        this();
        this.item = item;
        this.listener = listener;
        refresh();
        wireEvents();
    }
    
    public CartItem getItem(){
        return item;
    }
    
    
    public void refresh(){
        if(item == null){
            return;
        }
        Medicine medicine = item.getMedicine();
        medName.setText(medicine.getDisplayName());
        //f
        String details = medicine.getMedicineId() + " - " + medicine.getGenericName()
                + " - " + formatPeso(item.getUnitPrice()) + " each";
        Color detailColor = NORMAL_DETAIL_COLOR;
        int fontStyle = Font.PLAIN;
        if (item.isPrescriptionRequired()) {
            fontStyle = Font.BOLD;
            if (item.isPrescriptionCleared()) {
                details += "  |  Rx verified: " + item.getVerifiedPrescription();
                detailColor = RX_VERIFIED_COLOR;
            } else {
                details += "  |  Rx required";
                detailColor = RX_PENDING_COLOR;
            }
        }
        medIdUnitPriceLabel.setText(details);
        medIdUnitPriceLabel.setForeground(detailColor);
        medIdUnitPriceLabel.setFont(medIdUnitPriceLabel.getFont().deriveFont(fontStyle));

        lblTotalValue.setText(formatPeso(item.getLineTotal()));
        syncSpinner(item.getQuantity());
    }

    private void configureQuantitySpinner() {
        spnItemQuan.setModel(new SpinnerNumberModel(
                CartItem.MIN_QUANTITY, CartItem.MIN_QUANTITY, CartItem.MAX_QUANTITY, 1));

        // Apply a typed number as soon as it is valid, not only after Enter.
        if (spnItemQuan.getEditor() instanceof JSpinner.DefaultEditor) {
            JFormattedTextField field = ((JSpinner.DefaultEditor) spnItemQuan.getEditor()).getTextField();
            if (field.getFormatter() instanceof DefaultFormatter) {
                ((DefaultFormatter) field.getFormatter()).setCommitsOnValidEdit(true);
            }
        }
    }

    private void wireEvents() {
        spnItemQuan.addChangeListener(e -> {
            if (updatingFromModel || listener == null || item == null) {
                return;
            }
            listener.onQuantityChanged(this, item, ((Number) spnItemQuan.getValue()).intValue());
        });

        btnRemoveItems.addActionListener(e -> {
            if (listener != null && item != null) {
                listener.onRemoveRequested(this, item);
            }
        });
    }

    private void syncSpinner(int quantity) {
        Object current = spnItemQuan.getValue();
        if (current instanceof Number && ((Number) current).intValue() == quantity) {
            return; 
        }
        updatingFromModel = true;
        try {
            spnItemQuan.setValue(quantity);
        } finally {
            updatingFromModel = false;
        }
    }

   
    static String formatPeso(BigDecimal amount) {
        DecimalFormat format = new DecimalFormat("#,##0.00", DecimalFormatSymbols.getInstance(Locale.US));
        format.setRoundingMode(RoundingMode.HALF_UP);
        return "₱" + format.format(amount);
    }
    

       
                                                                                
                                                                             
                                      
       
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jSpinner1 = new javax.swing.JSpinner();
        medName = new javax.swing.JLabel();
        medIdUnitPriceLabel = new javax.swing.JLabel();
        lblTotalValue = new javax.swing.JLabel();
        lblLineTotal = new javax.swing.JLabel();
        btnRemoveItems = new javax.swing.JButton();
        spnItemQuan = new javax.swing.JSpinner();

        setBackground(new java.awt.Color(255, 255, 255));
        setBorder(new javax.swing.border.LineBorder(new java.awt.Color(204, 204, 204), 1, true));

        medName.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        medName.setText("Paracetamol 500 mg");

        medIdUnitPriceLabel.setFont(new java.awt.Font("Segoe UI", 0, 8)); // NOI18N
        medIdUnitPriceLabel.setForeground(new java.awt.Color(102, 102, 102));
        medIdUnitPriceLabel.setText("Med-324 - ₱5");

        lblTotalValue.setFont(new java.awt.Font("Segoe UI Black", 0, 10)); // NOI18N
        lblTotalValue.setText("₱5");

        lblLineTotal.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N
        lblLineTotal.setText("Total");

        btnRemoveItems.setFont(new java.awt.Font("Segoe UI Black", 0, 8)); // NOI18N
        btnRemoveItems.setForeground(new java.awt.Color(255, 51, 51));
        btnRemoveItems.setText("Remove");

        spnItemQuan.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(medIdUnitPriceLabel)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(medName)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 67, Short.MAX_VALUE)
                                .addComponent(spnItemQuan, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(18, 18, 18)
                        .addComponent(btnRemoveItems, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap())
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblLineTotal)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lblTotalValue)
                        .addGap(21, 21, 21))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(medName)
                    .addComponent(spnItemQuan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnRemoveItems))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(medIdUnitPriceLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblTotalValue)
                    .addComponent(lblLineTotal))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents


    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnRemoveItems;
    private javax.swing.JSpinner jSpinner1;
    private javax.swing.JLabel lblLineTotal;
    private javax.swing.JLabel lblTotalValue;
    private javax.swing.JLabel medIdUnitPriceLabel;
    private javax.swing.JLabel medName;
    private javax.swing.JSpinner spnItemQuan;
    // End of variables declaration//GEN-END:variables
}
