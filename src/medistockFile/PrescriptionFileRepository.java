package medistockFile;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import medistockModel.Prescription;


public class PrescriptionFileRepository {

    private static final Path DEFAULT_PATH = Path.of("data", "prescriptions.txt");
    private static final int CURRENT_FIELDS = 15;
    private static final int LEGACY_FIELDS = 14;

    private final Path filePath;

    public PrescriptionFileRepository() {
        this(DEFAULT_PATH);
    }

    
    public PrescriptionFileRepository(Path filePath) {
        this.filePath = filePath;
        try {
            ensureStorage();
        } catch (IOException e) {
            throw new IllegalStateException(
                    "Could not prepare prescription storage.", e);
        }
    }

    private void ensureStorage() throws IOException {
        Path parent = filePath.getParent();
        if (parent != null) {
            Files.createDirectories(parent);
        }
        if (Files.notExists(filePath)) {
            Files.createFile(filePath);
        }
    }

    public List<Prescription> findAll() throws IOException {
        ensureStorage();

        List<Prescription> prescriptions = new ArrayList<>();
        List<String> lines = Files.readAllLines(filePath, StandardCharsets.UTF_8);

        for (int i = 0; i < lines.size(); i++) {
            String line = lines.get(i);
            if (line.trim().isEmpty()) {
                continue;
            }
            prescriptions.add(parseLine(line, i + 1));
        }
        return prescriptions;
    }

    public Optional<Prescription> findById(String id) throws IOException {
        if (id == null) {
            return Optional.empty();
        }
        for (Prescription p : findAll()) {
            if (p.getPrescriptionId().equalsIgnoreCase(id.trim())) {
                return Optional.of(p);
            }
        }
        return Optional.empty();
    }

   
    public boolean save(Prescription prescription) throws IOException {
        List<Prescription> prescriptions = findAll();
        for (Prescription p : prescriptions) {
            if (p.getPrescriptionId().equalsIgnoreCase(
                    prescription.getPrescriptionId())) {
                return false;
            }
        }
        prescriptions.add(prescription);
        writeAll(prescriptions);
        return true;
    }

 
    public boolean update(Prescription updated) throws IOException {
        List<Prescription> prescriptions = findAll();
        for (int i = 0; i < prescriptions.size(); i++) {
            if (prescriptions.get(i).getPrescriptionId().equalsIgnoreCase(
                    updated.getPrescriptionId())) {
                prescriptions.set(i, updated);
                writeAll(prescriptions);
                return true;
            }
        }
        return false;
    }

    
    public void updateAll(List<Prescription> changed) throws IOException {
        List<Prescription> prescriptions = findAll();
        for (Prescription c : changed) {
            for (int i = 0; i < prescriptions.size(); i++) {
                if (prescriptions.get(i).getPrescriptionId().equalsIgnoreCase(
                        c.getPrescriptionId())) {
                    prescriptions.set(i, c);
                }
            }
        }
        writeAll(prescriptions);
    }


    private Prescription parseLine(String line, int lineNumber)
            throws IOException {

        List<String> f = splitRecord(line);

        if (f.size() != CURRENT_FIELDS && f.size() != LEGACY_FIELDS) {
            throw new IOException("prescriptions.txt line " + lineNumber
                    + " is not a valid prescription record (found "
                    + f.size() + " fields). If it looks like <<<<<<<, ======= "
                    + "or >>>>>>>, it is a leftover Git merge line and must be "
                    + "deleted.");
        }

        try {
            String id = f.get(0).trim();
            String patient = f.get(1);
            int age = Integer.parseInt(f.get(2).trim());
            String address = f.get(3);
            String contact = f.get(4);
            String doctor = f.get(5);
            LocalDate prescribed = LocalDate.parse(f.get(6).trim());
            LocalDate expiry = LocalDate.parse(f.get(7).trim());

            String medicineId;
            String medicineName;
            int authorized;
            int dispensed;
            int refills;
            String directions;
            String status;

            if (f.size() == CURRENT_FIELDS) {
                medicineId = f.get(8).trim();
                medicineName = f.get(9);
                authorized = Integer.parseInt(f.get(10).trim());
                dispensed = Integer.parseInt(f.get(11).trim());
                refills = Integer.parseInt(f.get(12).trim());
                directions = f.get(13);
                status = f.get(14).trim();
            } else {
                
                medicineId = "";
                medicineName = f.get(8);
                authorized = Integer.parseInt(f.get(9).trim());
                int remaining = Integer.parseInt(f.get(10).trim());
                refills = Integer.parseInt(f.get(11).trim());
                directions = f.get(12);
                status = f.get(13).trim();
                dispensed = authorized - remaining;
                
                if (!Prescription.isValidStatus(status)) {
                    status = Prescription.PENDING_REVIEW;
                }
            }

            if (id.isEmpty()) {
                throw new IOException("line " + lineNumber + ": empty ID.");
            }
            if (authorized <= 0 || dispensed < 0 || dispensed > authorized) {
                throw new IOException("line " + lineNumber
                        + ": invalid authorized/dispensed quantities.");
            }
            if (!Prescription.isValidStatus(status)) {
                throw new IOException("line " + lineNumber
                        + ": unknown status \"" + status + "\".");
            }

            return new Prescription(id, patient, age, address, contact,
                    doctor, prescribed, expiry, medicineId, medicineName,
                    authorized, dispensed, refills, directions, status);

        } catch (NumberFormatException | DateTimeParseException e) {
            throw new IOException("prescriptions.txt line " + lineNumber
                    + " has an invalid number or date.", e);
        }
    }

   
    private static List<String> splitRecord(String line) {
        List<String> parts = new ArrayList<>();
        StringBuilder current = new StringBuilder();

        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);
            if (c == '\\' && i + 1 < line.length()) {
                char next = line.charAt(i + 1);
                if (next == 'n') {
                    current.append('\n');
                } else {
                    current.append(next); // \\ or \|
                }
                i++;
            } else if (c == '|') {
                parts.add(current.toString());
                current.setLength(0);
            } else {
                current.append(c);
            }
        }
        parts.add(current.toString());
        return parts;
    }

   

    private static String escape(String text) {
        if (text == null) {
            return "";
        }
        return text.replace("\\", "\\\\")
                .replace("|", "\\|")
                .replace("\r", "")
                .replace("\n", "\\n");
    }

    private String toRecord(Prescription p) {
        return String.join("|",
                escape(p.getPrescriptionId()),
                escape(p.getPatientName()),
                String.valueOf(p.getPatientAge()),
                escape(p.getPatientAddress()),
                escape(p.getPatientContact()),
                escape(p.getDoctorName()),
                p.getPrescriptionDate().toString(),
                p.getExpiryDate().toString(),
                escape(p.getMedicineId()),
                escape(p.getMedicineName()),
                String.valueOf(p.getAuthorizedQuantity()),
                String.valueOf(p.getDispensedQuantity()),
                String.valueOf(p.getRefills()),
                escape(p.getDirections()),
                escape(p.getStatus()));
    }

   
    private void writeAll(List<Prescription> prescriptions) throws IOException {
        List<String> lines = new ArrayList<>();
        for (Prescription p : prescriptions) {
            lines.add(toRecord(p));
        }

        Path temp = filePath.resolveSibling(filePath.getFileName() + ".tmp");
        Files.write(temp, lines, StandardCharsets.UTF_8);
        Files.move(temp, filePath, StandardCopyOption.REPLACE_EXISTING);
    }
}