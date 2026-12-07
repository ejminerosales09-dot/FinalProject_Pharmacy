  
                                                                                                     

package medistockGui;

//wip
               

public class CartItemPanel extends javax.swing.JPanel {

       
                                     
    public CartItemPanel() {
        initComponents();
    }

       
                                                                                
                                                                             
                                      
       
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    @SuppressWarnings("unchecked")
    
    private void initComponents() {

        jSpinner1 = new javax.swing.JSpinner();
        medName = new javax.swing.JLabel();
        skuUnitPriceLabel = new javax.swing.JLabel();
        lblTotalValue = new javax.swing.JLabel();
        lblLineTotal = new javax.swing.JLabel();
        btnRemoveItems = new javax.swing.JButton();
        spnItemQuan = new javax.swing.JSpinner();

        setBackground(new java.awt.Color(255, 255, 255));
        setBorder(new javax.swing.border.LineBorder(new java.awt.Color(204, 204, 204), 1, true));

        medName.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        medName.setText("Paracetamol 500 mg");

        skuUnitPriceLabel.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N
        skuUnitPriceLabel.setForeground(new java.awt.Color(102, 102, 102));
        skuUnitPriceLabel.setText("Med-324 - ₱5");

        lblTotalValue.setFont(new java.awt.Font("Segoe UI Black", 0, 12)); // NOI18N
        lblTotalValue.setText("₱5");

        lblLineTotal.setText("Total");

        btnRemoveItems.setFont(new java.awt.Font("Segoe UI Black", 0, 9)); // NOI18N
        btnRemoveItems.setForeground(new java.awt.Color(255, 51, 51));
        btnRemoveItems.setText("Remove");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(skuUnitPriceLabel)
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(medName)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 67, Short.MAX_VALUE)
                                .addComponent(spnItemQuan, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(13, 13, 13)
                        .addComponent(btnRemoveItems)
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
                    .addComponent(btnRemoveItems, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(skuUnitPriceLabel)
                .addGap(21, 21, 21)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblTotalValue)
                    .addComponent(lblLineTotal))
                .addContainerGap())
        );
    }// </editor-fold>//GEN-END:initComponents


    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnRemoveItems;
    private javax.swing.JSpinner jSpinner1;
    private javax.swing.JLabel lblLineTotal;
    private javax.swing.JLabel lblTotalValue;
    private javax.swing.JLabel medName;
    private javax.swing.JLabel skuUnitPriceLabel;
    private javax.swing.JSpinner spnItemQuan;
    
}
    // End of variables declaration//GEN-END:variables
