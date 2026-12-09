
package medistockModel;



import java.math.BigDecimal;

public class Medicine {
    private final String medicineId;
    private final String sku;
    private final String brandName;
    private final String genericName;
    private final String strength;
    private final String dosageForm;
    private final String category;
    private final BigDecimal sellingPrice;
    private final boolean prescriptionRequired;


    public Medicine(String medicineId, String sku, String brandName, String genericName,
                    String strength, String dosageForm, String category,
                    BigDecimal sellingPrice, boolean prescriptionRequired) {
        
        this.medicineId = medicineId.trim();
        this.sku = sku.trim().toUpperCase();
        this.brandName = brandName.trim();
        this.genericName = genericName.trim();
        this.strength = strength.trim();
        this.dosageForm = dosageForm.trim();
        this.category = category.trim();
        this.sellingPrice = sellingPrice;
        this.prescriptionRequired = prescriptionRequired;

       
    }

    public String getMedicineId() {
        return medicineId; 
    }
    public String getSku() {
        return sku; 
    }
    public String getBrandName() { 
        return brandName;
    }
    public String getGenericName() {
        return genericName; 
    }
    public String getStrength() {
        return strength; }
    public String getDosageForm() { 
        return dosageForm; 
    }
    public String getCategory() { 
        return category; 
    }
    public BigDecimal getSellingPrice() {
        return sellingPrice; 
    }
    public boolean isPrescriptionRequired() {
        return prescriptionRequired; 
    }
    public String getDisplayName() { return brandName + " " + strength; }

    

}
    
   
