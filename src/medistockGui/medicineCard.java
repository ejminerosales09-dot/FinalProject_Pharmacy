  
                                                                                                     
                                                                                            
   
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */

package medistockGui;

   
  
               
   
/**
 *
 * @author user
 */
public class medicineCard extends javax.swing.JPanel {

       
                                    
       
    /**
     * Creates new form medicineCard
     */
    public medicineCard() {
        initComponents();
    }

       
                                                                                
                                                                             
                                      
       
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    @SuppressWarnings("unchecked")
    
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        dosageLabel = new javax.swing.JLabel();
        therapeuticCategoryLbl = new javax.swing.JLabel();
        stockLbl = new javax.swing.JLabel();
        sellpriceLbl = new javax.swing.JLabel();

        setBackground(new java.awt.Color(255, 255, 255));
        setBorder(new javax.swing.border.LineBorder(new java.awt.Color(204, 204, 204), 1, true));

        jLabel1.setText("image(wip)");

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel2.setText("jLabel2");

        dosageLabel.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N
        dosageLabel.setForeground(new java.awt.Color(153, 153, 153));
        dosageLabel.setText("500 mg");

        therapeuticCategoryLbl.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N
        therapeuticCategoryLbl.setForeground(new java.awt.Color(153, 153, 153));
        therapeuticCategoryLbl.setText("Antibiotic");

        stockLbl.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N
        stockLbl.setForeground(new java.awt.Color(153, 153, 153));
        stockLbl.setText("Stock: 320");

        sellpriceLbl.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        sellpriceLbl.setText("₱");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(dosageLabel)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(therapeuticCategoryLbl))
                            .addComponent(jLabel2)
                            .addComponent(jLabel1))
                        .addContainerGap(70, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(sellpriceLbl)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(stockLbl)
                        .addGap(15, 15, 15))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addGap(0, 0, 0)
                .addComponent(jLabel2)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(dosageLabel)
                    .addComponent(therapeuticCategoryLbl))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 37, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(sellpriceLbl)
                    .addComponent(stockLbl))
                .addGap(15, 15, 15))
        );
    }// </editor-fold>//GEN-END:initComponents


    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel dosageLabel;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel sellpriceLbl;
    private javax.swing.JLabel stockLbl;
    private javax.swing.JLabel therapeuticCategoryLbl;
    
}
    // End of variables declaration//GEN-END:variables
