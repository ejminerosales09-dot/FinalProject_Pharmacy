
package medistockFile;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import medistockModel.Prescription;

public class PrescriptionFileRepository {


    private static final Path FILE_PATH =
            Path.of("data", "prescriptions.txt");

    public PrescriptionFileRepository() {
        try {
            ensureStorage();
        } catch (IOException e) {
            throw new IllegalStateException(
                    "Could not prepare prescription storage.", e);
        }
    }

    private void ensureStorage() throws IOException {
        Files.createDirectories(FILE_PATH.getParent());

        if (Files.notExists(FILE_PATH)) {
            Files.createFile(FILE_PATH);
        }
    }

    public List<Prescription> findAll() throws IOException {
        ensureStorage();

        List<Prescription> prescriptions = new ArrayList<>();

        for (String line : Files.readAllLines(
                FILE_PATH, StandardCharsets.UTF_8)) {

            if (line.trim().isEmpty()) {
                continue;
            }

            String[] data = line.split("\\|", -1);

            if (data.length != 14) {
                continue;
            }

            prescriptions.add(new Prescription(
                    data[0],
                    data[1],
                    Integer.parseInt(data[2]),
                    data[3],
                    data[4],
                    data[5],
                    data[6],
                    data[7],
                    data[8],
                    Integer.parseInt(data[9]),
                    Integer.parseInt(data[10]),
                    Integer.parseInt(data[11]),
                    data[12],
                    data[13]
            ));
        }

        return prescriptions;
    }

    public Optional<Prescription> findById(String id)
            throws IOException {

        return findAll().stream()
                .filter(p -> p.getPrescriptionId().equalsIgnoreCase(id))
                .findFirst();
    }

    public boolean save(Prescription prescription)
            throws IOException {

        if (findById(prescription.getPrescriptionId()).isPresent()) {
            return false;
        }

        String record = String.join("|",
                prescription.getPrescriptionId(),
                prescription.getPatientName(),
                String.valueOf(prescription.getPatientAge()),
                prescription.getAddress(),
                prescription.getPatientContact(),
                prescription.getDoctorName(),
                prescription.getPrescriptionDate(),
                prescription.getExpiryDate(),
                prescription.getMedicineName(),
                String.valueOf(prescription.getAuthorizedQuantity()),
                String.valueOf(prescription.getRemainingQuantity()),
                String.valueOf(prescription.getRefills()),
                prescription.getDirections(),
                prescription.getStatus()
        );

        Files.writeString(FILE_PATH,
                record + System.lineSeparator(),
                StandardCharsets.UTF_8,
                StandardOpenOption.CREATE,
                StandardOpenOption.APPEND);

        return true;
    }
}
