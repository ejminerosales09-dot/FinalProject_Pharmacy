
package medistockModel;

import java.time.LocalDate;


public class Prescription {

    
    public static final String PENDING_REVIEW = "Pending Review";
    public static final String VERIFIED = "Verified";
    public static final String REJECTED = "Rejected";
    public static final String EXPIRED = "Expired";
    public static final String COMPLETED = "Completed";

    public static final String[] ALL_STATUSES = {
        PENDING_REVIEW, VERIFIED, REJECTED, EXPIRED, COMPLETED
    };

    private final String prescriptionId;
    private final String patientName;
    private final int patientAge;
    private final String patientAddress;
    private final String patientContact;
    private final String doctorName;
    private final LocalDate prescriptionDate;
    private final LocalDate expiryDate;
    private final String medicineId;
    private final String medicineName;
    private final int authorizedQuantity;
    private int dispensedQuantity;
    private final int refills;
    private final String directions;
    private String status;

    public Prescription(String prescriptionId, String patientName,
            int patientAge, String patientAddress, String patientContact,
            String doctorName, LocalDate prescriptionDate,
            LocalDate expiryDate, String medicineId, String medicineName,
            int authorizedQuantity, int dispensedQuantity, int refills,
            String directions, String status) {

        this.prescriptionId = prescriptionId;
        this.patientName = patientName;
        this.patientAge = patientAge;
        this.patientAddress = patientAddress;
        this.patientContact = patientContact;
        this.doctorName = doctorName;
        this.prescriptionDate = prescriptionDate;
        this.expiryDate = expiryDate;
        this.medicineId = medicineId;
        this.medicineName = medicineName;
        this.authorizedQuantity = authorizedQuantity;
        this.dispensedQuantity = dispensedQuantity;
        this.refills = refills;
        this.directions = directions;
        this.status = status;
    }

    public static boolean isValidStatus(String status) {
        for (String valid : ALL_STATUSES) {
            if (valid.equals(status)) {
                return true;
            }
        }
        return false;
    }

    public String getPrescriptionId() { return prescriptionId; }
    public String getPatientName() { return patientName; }
    public int getPatientAge() { return patientAge; }
    public String getPatientAddress() { return patientAddress; }
    public String getPatientContact() { return patientContact; }
    public String getDoctorName() { return doctorName; }
    public LocalDate getPrescriptionDate() { return prescriptionDate; }
    public LocalDate getExpiryDate() { return expiryDate; }
    public String getMedicineId() { return medicineId; }
    public String getMedicineName() { return medicineName; }
    public int getAuthorizedQuantity() { return authorizedQuantity; }
    public int getDispensedQuantity() { return dispensedQuantity; }
    public int getRefills() { return refills; }
    public String getDirections() { return directions; }
    public String getStatus() { return status; }

   
    public int getRemainingQuantity() {
        return authorizedQuantity - dispensedQuantity;
    }

    
    public void setDispensedQuantity(int dispensedQuantity) {
        this.dispensedQuantity = dispensedQuantity;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}