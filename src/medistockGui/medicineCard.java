  
                                                                                                     
                                                                                            
   
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */

package medistockGui;

   
import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Point;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JComponent;
import javax.swing.SwingUtilities;
import medistockModel.Account;
import medistockModel.Medicine;  
               
public class medicineCard extends javax.swing.JPanel {

private Medicine medicine;       

    public interface SelectionListener{
        void onMedicineSelected(Medicine medicine);
    }
    
    private static final Color HOVER_BACKGROUND = new Color(240,246,255);
    
    private SelectionListener selectionListener;
    private Color normalBackground;
    
                                    
       
 
    public medicineCard() {
        initComponents();
        installClickHandling();
    }
  public medicineCard(Medicine medicine){
    initComponents();
     setPreferredSize(new Dimension(170, 140));
     installClickHandling();
    setMedicine(medicine);
  }

  
  public void setSelectionListner(SelectionListener listener) {
      this.selectionListener = listener;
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
  
  private void installClickHandling(){
      normalBackground = getBackground();
      
        MouseAdapter handler = new MouseAdapter() {
          @Override
          public void mouseReleased(MouseEvent e) {
             
              if (SwingUtilities.isLeftMouseButton(e) && contains(toCardPoint(e))) {
                  if (selectionListener != null && medicine != null) {
                      selectionListener.onMedicineSelected(medicine);
                  }
              }
  }

          @Override
          public void mouseEntered(MouseEvent e){
              setBackground(HOVER_BACKGROUND);
          }
          
          public void mouseExited(MouseEvent e){
              if(!contains(toCardPoint(e))){
                  setBackground(normalBackground);
              }
          }
          
        };
        attachClickHandler(this,handler);
        }

  private Point toCardPoint(MouseEvent e) {
      return SwingUtilities.convertPoint(e.getComponent(), e.getPoint(), this);
  }

  private static void attachClickHandler(Component component, MouseAdapter handler) {
      component.addMouseListener(handler);
      component.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
      if (component instanceof Container) {
          for (Component child : ((Container) component).getComponents()) {
              attachClickHandler(child, handler);
          }
      }
  }

  private static void applyToolTip(Component component, String text) {
      if (component instanceof JComponent) {
          ((JComponent) component).setToolTipText(text);
      }
      if (component instanceof Container) {
          for (Component child : ((Container) component).getComponents()) {
              applyToolTip(child, text);
          }
      }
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
