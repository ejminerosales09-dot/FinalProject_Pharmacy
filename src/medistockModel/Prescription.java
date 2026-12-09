
package medistockModel;


public class Prescription {
    
    private final String prescriptionId;
    private final String patientName;
    private final int patientAge;
    private final String address;
    private final String patientContact;
    private final String doctorName;
    private final String prescriptionDate;
    private final String expiryDate;
    private final String medicineName;
    private final int authorizedQuantity;
    private int remainingQuantity;
    private final int refills;
    private final String directions;
    private String status;

    public Prescription(String prescriptionId, String patientName,
            int patientAge, String address, String patientContact,
            String doctorName, String prescriptionDate, String expiryDate,
            String medicineName, int authorizedQuantity, int remainingQuantity,
            int refills, String directions, String status) {

        this.prescriptionId = prescriptionId;
        this.patientName = patientName;
        this.patientAge = patientAge;
        this.address = address;
        this.patientContact = patientContact;
        this.doctorName = doctorName;
        this.prescriptionDate = prescriptionDate;
        this.expiryDate = expiryDate;
        this.medicineName = medicineName;
        this.authorizedQuantity = authorizedQuantity;
        this.remainingQuantity = remainingQuantity;
        this.refills = refills;
        this.directions = directions;
        this.status = status;
    }

    public String getPrescriptionId() { return prescriptionId; }
    public String getPatientName() { return patientName; }
    public int getPatientAge() { return patientAge; }
    public String getAddress() { return address; }
    public String getPatientContact() { return patientContact; }
    public String getDoctorName() { return doctorName; }
    public String getPrescriptionDate() { return prescriptionDate; }
    public String getExpiryDate() { return expiryDate; }
    public String getMedicineName() { return medicineName; }
    public int getAuthorizedQuantity() { return authorizedQuantity; }
    public int getRemainingQuantity() { return remainingQuantity; }
    public int getRefills() { return refills; }
    public String getDirections() { return directions; }
    public String getStatus() { return status; }

    public void setRemainingQuantity(int remainingQuantity) {
        this.remainingQuantity = remainingQuantity;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
