
package medistockModel;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class MedicineData {
    
    public static List<Medicine> getDefaultMedicines(){
        List<Medicine> medicine = new ArrayList<>();
        
         //med detail
         // Arrangement: medicineId, barcode, brandName, genericName, strength, dosageForm, category, sellingPrice, prescriptionRequired
        medicine.add(new Medicine(
                "M001", "2000000000015", "Biogesic", "Paracetamol",
                "500mg", "Tablet", "Analgesic",
                new BigDecimal("3.50"), false));

        medicine.add(new Medicine(
                "M002", "2000000000022", "Amoxil", "Amoxicillin",
                "500mg", "Capsule", "Antibiotic",
                new BigDecimal("12.00"), true));

        medicine.add(new Medicine(
                "M003", "2000000000039", "Zyrtec", "Cetirizine",
                "10mg", "Tablet", "Antihistamine",
                new BigDecimal("8.50"), false));

        medicine.add(new Medicine(
                "M004", "2000000000046", "Glucophage", "Metformin",
                "500mg", "Tablet", "Antidiabetic",
                new BigDecimal("5.50"), true));

        medicine.add(new Medicine(
                "M005", "2000000000053", "Losec", "Omeprazole",
                "20mg", "Capsule", "Antacid",
                new BigDecimal("15.00"), true));

        medicine.add(new Medicine(
                "M006", "2000000000060", "Advil", "Ibuprofen",
                "200mg", "Tablet", "Analgesic",
                new BigDecimal("6.00"), false));

        medicine.add(new Medicine(
                "M007", "2000000000077", "Norvasc", "Amlodipine",
                "5mg", "Tablet", "Antihypertensive",
                new BigDecimal("9.00"), true));

        medicine.add(new Medicine(
                "M008", "2000000000084", "Poten-Cee", "Vitamin C",
                "500mg", "Tablet", "Supplement",
                new BigDecimal("2.50"), false));

        medicine.add(new Medicine(
                "M009", "2000000000091", "Cozaar", "Losartan",
                "50mg", "Tablet", "Antihypertensive",
                new BigDecimal("10.50"), true));

        medicine.add(new Medicine(
                "M010", "2000000000107", "Ponstan", "Mefenamic Acid",
                "500mg", "Capsule", "Analgesic",
                new BigDecimal("4.50"), false));
        
            
        return medicine;
    }
}
