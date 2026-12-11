package medistockService;

import java.io.IOException;
import java.time.Clock;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import medistockFile.PrescriptionFileRepository;
import medistockModel.Prescription;


public class PrescriptionService {

    private final PrescriptionFileRepository repository;
    private final Clock clock;

    public PrescriptionService() {
        this(new PrescriptionFileRepository(), Clock.systemDefaultZone());
    }

   
    public PrescriptionService(PrescriptionFileRepository repository, Clock clock) {
        this.repository = repository;
        this.clock = clock;
    }

   
    public void addPrescription(Prescription input) throws IOException {
        if (input == null) {
            throw new IllegalArgumentException("Prescription cannot be empty.");
        }

        String id = clean(input.getPrescriptionId());
        requireText(id, "Prescription ID");
        requireText(clean(input.getPatientName()), "Patient name");
        requireText(clean(input.getPatientAddress()), "Patient address");
        requireText(clean(input.getPatientContact()), "Patient contact");
        requireText(clean(input.getDoctorName()), "Prescribing doctor");
        requireText(clean(input.getMedicineName()), "Medicine");
        requireText(clean(input.getDirections()), "Directions");

        if (input.getPatientAge() < 1 || input.getPatientAge() > 130) {
            throw new IllegalArgumentException(
                    "Patient age must be between 1 and 130.");
        }
        if (input.getPrescriptionDate() == null || input.getExpiryDate() == null) {
            throw new IllegalArgumentException(
                    "Prescription date and expiry date are required.");
        }
        if (input.getExpiryDate().isBefore(input.getPrescriptionDate())) {
            throw new IllegalArgumentException(
                    "Expiry date cannot be before the prescription date.");
        }
        if (input.getAuthorizedQuantity() <= 0) {
            throw new IllegalArgumentException(
                    "Authorized quantity must be greater than zero.");
        }
        if (input.getRefills() < 0) {
            throw new IllegalArgumentException("Refills cannot be negative.");
        }

        Prescription fresh = new Prescription(
                id,
                clean(input.getPatientName()),
                input.getPatientAge(),
                clean(input.getPatientAddress()),
                clean(input.getPatientContact()),
                clean(input.getDoctorName()),
                input.getPrescriptionDate(),
                input.getExpiryDate(),
                clean(input.getMedicineId()),
                clean(input.getMedicineName()),
                input.getAuthorizedQuantity(),
                0,
                input.getRefills(),
                clean(input.getDirections()),
                Prescription.PENDING_REVIEW);

        if (!repository.save(fresh)) {
            throw new IllegalArgumentException(
                    "A prescription with ID " + id + " already exists.");
        }

       
        updateExpiredPrescriptions();
    }

  

 
    public List<Prescription> getAllPrescriptions() throws IOException {
        updateExpiredPrescriptions();
        return repository.findAll();
    }

   
    public Prescription getPrescriptionById(String id) throws IOException {
        updateExpiredPrescriptions();
        return repository.findById(id).orElse(null);
    }

    public List<Prescription> searchPrescriptions(
            List<Prescription> source, String keyword, String status) {

        String search = keyword == null
                ? "" : keyword.trim().toLowerCase(Locale.ROOT);
        boolean anyStatus = status == null || status.isEmpty()
                || status.equals("All Status");

        List<Prescription> results = new ArrayList<>();
        for (Prescription p : source) {
            boolean keywordOk = search.isEmpty()
                    || contains(p.getPrescriptionId(), search)
                    || contains(p.getPatientName(), search)
                    || contains(p.getDoctorName(), search)
                    || contains(p.getMedicineName(), search)
                    || contains(p.getMedicineId(), search);
            boolean statusOk = anyStatus || status.equals(p.getStatus());
            if (keywordOk && statusOk) {
                results.add(p);
            }
        }
        return results;
    }

    public int countByStatus(List<Prescription> source, String status) {
        int count = 0;
        for (Prescription p : source) {
            if (p.getStatus().equals(status)) {
                count++;
            }
        }
        return count;
    }

 

    public void verifyPrescription(String id) throws IOException {
        Prescription p = findOrThrow(id);
        failIfExpired(p);

        if (!Prescription.PENDING_REVIEW.equals(p.getStatus())) {
            throw new IllegalStateException(
                    "Only Pending Review prescriptions can be verified. "
                    + "This one is " + p.getStatus() + ".");
        }
        p.setStatus(Prescription.VERIFIED);
        repository.update(p);
    }

    public void rejectPrescription(String id) throws IOException {
        Prescription p = findOrThrow(id);
        failIfExpired(p);

        if (!Prescription.PENDING_REVIEW.equals(p.getStatus())) {
            throw new IllegalStateException(
                    "Only Pending Review prescriptions can be rejected. "
                    + "This one is " + p.getStatus() + ".");
        }
        p.setStatus(Prescription.REJECTED);
        repository.update(p);
    }

    /** Dispenses part (or all) of the remaining authorized quantity. */
    public void dispenseMedicine(String id, int quantity) throws IOException {
        if (quantity <= 0) {
            throw new IllegalArgumentException(
                    "Quantity to dispense must be greater than zero.");
        }

        Prescription p = findOrThrow(id);
        failIfExpired(p);

        if (!Prescription.VERIFIED.equals(p.getStatus())) {
            throw new IllegalStateException(
                    "Only Verified prescriptions can be dispensed. "
                    + "This one is " + p.getStatus() + ".");
        }
        if (quantity > p.getRemainingQuantity()) {
            throw new IllegalArgumentException(
                    "Cannot dispense " + quantity + ". Only "
                    + p.getRemainingQuantity() + " remaining.");
        }

        p.setDispensedQuantity(p.getDispensedQuantity() + quantity);
        if (p.getRemainingQuantity() == 0) {
            p.setStatus(Prescription.COMPLETED);
        }
        repository.update(p);
    }

  
    public int updateExpiredPrescriptions() throws IOException {
        List<Prescription> changed = new ArrayList<>();
        for (Prescription p : repository.findAll()) {
            if (shouldExpire(p)) {
                p.setStatus(Prescription.EXPIRED);
                changed.add(p);
            }
        }
        if (!changed.isEmpty()) {
            repository.updateAll(changed);
        }
        return changed.size();
    }

  

    private Prescription findOrThrow(String id) throws IOException {
        Prescription p = repository.findById(id).orElse(null);
        if (p == null) {
            throw new IllegalArgumentException(
                    "Prescription " + id + " was not found.");
        }
        return p;
    }

   
    private void failIfExpired(Prescription p) throws IOException {
        if (shouldExpire(p)) {
            p.setStatus(Prescription.EXPIRED);
            repository.update(p);
        }
        if (Prescription.EXPIRED.equals(p.getStatus())) {
            throw new IllegalStateException(
                    "This prescription is expired (valid until "
                    + p.getExpiryDate() + ").");
        }
    }

    private boolean shouldExpire(Prescription p) {
        boolean canExpire = Prescription.PENDING_REVIEW.equals(p.getStatus())
                || Prescription.VERIFIED.equals(p.getStatus());
        return canExpire && LocalDate.now(clock).isAfter(p.getExpiryDate());
    }

    private static String clean(String text) {
        return text == null ? "" : text.trim();
    }

    private static void requireText(String value, String fieldName) {
        if (value.isEmpty()) {
            throw new IllegalArgumentException(fieldName + " is required.");
        }
    }

    private static boolean contains(String value, String lowerKeyword) {
        return value != null
                && value.toLowerCase(Locale.ROOT).contains(lowerKeyword);
    }
}