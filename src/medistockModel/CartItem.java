
package medistockModel;


import java.math.BigDecimal;
import java.util.Objects;

public class CartItem {
    public static final int MIN_QUANTITY = 1;
    public static final int MAX_QUANTITY = 999;
    
    private final Medicine medicine;
    private int quantity;
    
    
    //Prescription ID that a pharmacist verified for this line, Von part.
    private String verifiedPrescriptionID;
    
    public CartItem(Medicine medicine){
        this(medicine, MIN_QUANTITY);
    }
    public CartItem(Medicine  medicine, int quantity){
        this.medicine = Objects.requireNonNull(medicine, "medicine");
        this.quantity = clamp(quantity);
    }
    
    public Medicine getMedicine(){
        return medicine;
    }
    public int getQuantity(){
        return quantity;
        
    }
    public int setQuantity(int newQuantity){
        int applied = clamp(newQuantity);
        if(applied != quantity){
            quantity = applied;
            verifiedPrescriptionID = null;
        }
        return quantity;
    }
    public BigDecimal getUnitPrice(){
        return medicine.getSellingPrice();
    }
   public BigDecimal getLineTotal(){
       return medicine.getSellingPrice().multiply(BigDecimal.valueOf(quantity));
   }
    
   public boolean isPrescriptionRequired(){
       return medicine.isPrescriptionRequired();
   }
    public boolean isPrescriptionCleared() {
        return !isPrescriptionRequired() || verifiedPrescriptionID != null;
    }
   
   public String getVerifiedPrescription(){
       return verifiedPrescriptionID;
   }
   public void markPrescriptionVerified(String prescriptionID){
       this.verifiedPrescriptionID = Objects.requireNonNull(prescriptionID, "prescriptionId");
   }
   public void clearPrescriptionVerification(){
       this.verifiedPrescriptionID = null;
   }
   
   private static int clamp(int value){
       return Math.max(MIN_QUANTITY, Math.min(MAX_QUANTITY, value));
   }
    
}
