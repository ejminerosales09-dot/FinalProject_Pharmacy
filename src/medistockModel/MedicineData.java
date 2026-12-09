package medistockModel;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class MedicineData {

    public static List<Medicine> getDefaultMedicines() {
        List<Medicine> medicine = new ArrayList<>();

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

        medicine.add(new Medicine(
                "M011", "2000000000114", "Neozep Forte", "Phenylephrine + Chlorphenamine + Paracetamol",
                "10mg/2mg/500mg", "Tablet", "Decongestant",
                new BigDecimal("6.50"), false));

        medicine.add(new Medicine(
                "M012", "2000000000121", "Solmux", "Carbocisteine",
                "500mg", "Capsule", "Mucolytic",
                new BigDecimal("11.00"), false));

        medicine.add(new Medicine(
                "M013", "2000000000138", "Diatabs", "Loperamide",
                "2mg", "Capsule", "Antidiarrheal",
                new BigDecimal("8.00"), false));

        medicine.add(new Medicine(
                "M014", "2000000000145", "Kremil-S", "Aluminum Hydroxide + Magnesium Hydroxide + Simeticone",
                "178mg/233mg/30mg", "Tablet", "Antacid",
                new BigDecimal("7.50"), false));

        medicine.add(new Medicine(
                "M015", "2000000000152", "Alaxan FR", "Ibuprofen + Paracetamol",
                "200mg/325mg", "Capsule", "Analgesic",
                new BigDecimal("8.25"), false));

        medicine.add(new Medicine(
                "M016", "2000000000169", "Lipitor", "Atorvastatin",
                "20mg", "Tablet", "Antilipidemic",
                new BigDecimal("18.50"), true));

        medicine.add(new Medicine(
                "M017", "2000000000176", "Ventolin", "Salbutamol",
                "100mcg", "Inhaler", "Bronchodilator",
                new BigDecimal("320.00"), true));

        medicine.add(new Medicine(
                "M018", "2000000000183", "Augmentin", "Amoxicillin + Clavulanic Acid",
                "625mg", "Tablet", "Antibiotic",
                new BigDecimal("45.00"), true));

        medicine.add(new Medicine(
                "M019", "2000000000190", "Tempra", "Paracetamol",
                "250mg/5mL", "Syrup", "Analgesic",
                new BigDecimal("145.00"), false));

        medicine.add(new Medicine(
                "M020", "2000000000206", "Enervon", "Multivitamins + Vitamin C",
                "500mg", "Tablet", "Supplement",
                new BigDecimal("7.00"), false));

        medicine.add(new Medicine(
                "M021", "2000000000213", "Claritin", "Loratadine",
                "10mg", "Tablet", "Antihistamine",
                new BigDecimal("22.00"), false));

        medicine.add(new Medicine(
                "M022", "2000000000220", "Zithromax", "Azithromycin",
                "500mg", "Tablet", "Antibiotic",
                new BigDecimal("85.00"), true));

        medicine.add(new Medicine(
                "M023", "2000000000237", "Plavix", "Clopidogrel",
                "75mg", "Tablet", "Antiplatelet",
                new BigDecimal("28.00"), true));

        medicine.add(new Medicine(
                "M024", "2000000000244", "Ceelin", "Ascorbic Acid",
                "100mg/5mL", "Syrup", "Supplement",
                new BigDecimal("135.00"), false));

        medicine.add(new Medicine(
                "M025", "2000000000251", "Buscopan", "Hyoscine-N-butylbromide",
                "10mg", "Tablet", "Antispasmodic",
                new BigDecimal("24.50"), false));

        return medicine;
    }
}