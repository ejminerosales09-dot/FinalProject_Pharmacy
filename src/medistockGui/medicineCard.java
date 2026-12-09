  
                                                                                                     
                                                                                            
   
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */

package medistockGui;

   
import java.awt.Dimension;
import medistockModel.Medicine;  
               
public class medicineCard extends javax.swing.JPanel {

private Medicine medicine;       
                                    
       
 
    public medicineCard() {
        initComponents();
    }
  public medicineCard(Medicine medicine){
    initComponents();
     setPreferredSize(new Dimension(170, 140));
    setMedicine(medicine);
  }
  
  public void setMedicine(Medicine m){
      this.medicine = m;
      medName.setText(m.getBrandName());
      dosageLabel.setText(m.getStrength() + " " + m.getDosageForm());
      therapeuticCategoryLbl.setText(m.getCategory());
      sellpriceLbl.setText("₱" + m.getSellingPrice().toPlainString());
      
  }
  public Medicine getMedicine(){
      return medicine;
  }


                                                                                
                                                                             
                                      
       
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        medName = new javax.swing.JLabel();
        dosageLabel = new javax.swing.JLabel();
        therapeuticCategoryLbl = new javax.swing.JLabel();
        sellpriceLbl = new javax.swing.JLabel();

        setBackground(new java.awt.Color(255, 255, 255));
        setBorder(new javax.swing.border.LineBorder(new java.awt.Color(204, 204, 204), 1, true));

        medName.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        medName.setText("jLabel2");

        dosageLabel.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N
        dosageLabel.setForeground(new java.awt.Color(153, 153, 153));
        dosageLabel.setText("500 mg");

        therapeuticCategoryLbl.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N
        therapeuticCategoryLbl.setForeground(new java.awt.Color(153, 153, 153));
        therapeuticCategoryLbl.setText("Antibiotic");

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
                        .addComponent(dosageLabel)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(therapeuticCategoryLbl))
                    .addComponent(medName)
                    .addComponent(sellpriceLbl))
                .addContainerGap(70, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addComponent(medName)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(dosageLabel)
                    .addComponent(therapeuticCategoryLbl))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 27, Short.MAX_VALUE)
                .addComponent(sellpriceLbl)
                .addGap(15, 15, 15))
        );
    }// </editor-fold>//GEN-END:initComponents


    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel dosageLabel;
    private javax.swing.JLabel medName;
    private javax.swing.JLabel sellpriceLbl;
    private javax.swing.JLabel therapeuticCategoryLbl;
    // End of variables declaration//GEN-END:variables
}