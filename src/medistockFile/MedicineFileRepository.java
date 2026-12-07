
package medistockFile;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import medistockModel.Medicine;

public class MedicineFileRepository {

    private static final Path FILE_PATH =
            Path.of("data", "medicines.txt");

    public MedicineFileRepository() {
        try {
            ensureStorage();
        } catch (IOException e) {
            throw new IllegalStateException(
                    "Could not prepare medicine storage.", e);
        }
    }

    private void ensureStorage() throws IOException {
        Files.createDirectories(FILE_PATH.getParent());

        if (Files.notExists(FILE_PATH)) {
            Files.createFile(FILE_PATH);
        }
    }

   
    public List<Medicine> findAll() throws IOException {
        ensureStorage();

        List<Medicine> medicines = new ArrayList<>();

        for (String line : Files.readAllLines(
                FILE_PATH, StandardCharsets.UTF_8)) {

            if (line.trim().isEmpty()) {
                continue;
            }

            String[] data = line.split("\\|", -1);

            if (data.length != 7) {
                continue;
            }

            try {
                medicines.add(new Medicine(
                        data[0],
                        data[1],
                        data[2],
                        Double.parseDouble(data[3]),
                        Integer.parseInt(data[4]),
                        data[5],
                        Boolean.parseBoolean(data[6])
                ));
            } catch (NumberFormatException e) {
                
            }
        }

        return medicines;
    }

    
    public Optional<Medicine> findById(String id)
            throws IOException {

        return findAll().stream()
                .filter(m -> m.getMedicineId()
                .equalsIgnoreCase(id))
                .findFirst();
    }

   
    public boolean save(Medicine medicine) throws IOException {

        if (findById(medicine.getMedicineId()).isPresent()) {
            return false;
        }

        String record = toRecord(medicine);

        Files.writeString(FILE_PATH,
                record + System.lineSeparator(),
                StandardCharsets.UTF_8,
                StandardOpenOption.CREATE,
                StandardOpenOption.APPEND);

        return true;
    }

   
    public boolean update(Medicine updatedMedicine)
            throws IOException {

        List<Medicine> medicines = findAll();
        boolean found = false;

        for (int i = 0; i < medicines.size(); i++) {

            if (medicines.get(i).getMedicineId()
                    .equalsIgnoreCase(
                            updatedMedicine.getMedicineId())) {

                medicines.set(i, updatedMedicine);
                found = true;
                break;
            }
        }

        if (found) {
            writeAll(medicines);
        }

        return found;
    }

    
    public boolean delete(String id) throws IOException {

        List<Medicine> medicines = findAll();

        boolean removed = medicines.removeIf(
                m -> m.getMedicineId().equalsIgnoreCase(id));

        if (removed) {
            writeAll(medicines);
        }

        return removed;
    }

   
    public List<Medicine> search(String keyword)
            throws IOException {

        List<Medicine> results = new ArrayList<>();

        String searchText = keyword.toLowerCase().trim();

        for (Medicine medicine : findAll()) {

            if (medicine.getMedicineId()
                    .toLowerCase().contains(searchText)
                    || medicine.getMedicineName()
                    .toLowerCase().contains(searchText)) {

                results.add(medicine);
            }
        }

        return results;
    }

    
    public List<Medicine> findLowStock(int threshold)
            throws IOException {

        List<Medicine> results = new ArrayList<>();

        for (Medicine medicine : findAll()) {

            if (medicine.getStockQuantity() <= threshold) {
                results.add(medicine);
            }
        }

        return results;
    }

    
    public boolean updateStock(String id, int newQuantity)
            throws IOException {

        if (newQuantity < 0) {
            throw new IllegalArgumentException(
                    "Stock quantity cannot be negative.");
        }

        Optional<Medicine> result = findById(id);

        if (result.isEmpty()) {
            return false;
        }

        Medicine medicine = result.get();
        medicine.setStockQuantity(newQuantity);

        return update(medicine);
    }

   
    private String toRecord(Medicine medicine) {

        return String.join("|",
                medicine.getMedicineId(),
                medicine.getMedicineName(),
                medicine.getCategory(),
                String.valueOf(medicine.getPrice()),
                String.valueOf(medicine.getStockQuantity()),
                medicine.getExpiryDate(),
                String.valueOf(
                        medicine.isPrescriptionRequired())
        );
    }

   
    private void writeAll(List<Medicine> medicines)
            throws IOException {

        List<String> records = new ArrayList<>();

        for (Medicine medicine : medicines) {
            records.add(toRecord(medicine));
        }

        Files.write(FILE_PATH,
                records,
                StandardCharsets.UTF_8,
                StandardOpenOption.CREATE,
                StandardOpenOption.TRUNCATE_EXISTING);
    }
}
