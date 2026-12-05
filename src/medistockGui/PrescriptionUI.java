
package medistockGui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

import medistockFile.PrescriptionFileRepository;
import medistockFile.MedicineFileRepository;
import medistockModel.Prescription;
import medistockModel.Medicine;

public class PrescriptionUI extends JFrame {

    private JTable prescriptionTable;
    private DefaultTableModel tableModel;
    private JTextField searchField;
    private JComboBox<String> statusFilter;

    private PrescriptionFileRepository repository =
            new PrescriptionFileRepository();

    private MedicineFileRepository medicineRepository =
            new MedicineFileRepository();

    public PrescriptionUI() {

        setTitle("Prescription Management");
        setSize(1200, 750);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        initializeUI();
        loadPrescriptions();
    }

    private void initializeUI() {

        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(20, 20, 20, 20));
        mainPanel.setBackground(new Color(245, 247, 250));

      
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setOpaque(false);

        JLabel titleLabel = new JLabel("Prescription");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 28));

        JButton addButton = new JButton("+ Prescription");

        headerPanel.add(titleLabel, BorderLayout.WEST);
        headerPanel.add(addButton, BorderLayout.EAST);

     
        JPanel filterPanel = new JPanel(
                new FlowLayout(FlowLayout.LEFT));
        filterPanel.setOpaque(false);

        searchField = new JTextField(30);
        searchField.setPreferredSize(new Dimension(300, 35));

        statusFilter = new JComboBox<>(
                new String[]{
                    "All Status",
                    "Pending",
                    "Verified",
                    "Rejected",
                    "Expired"
                });

        filterPanel.add(searchField);
        filterPanel.add(statusFilter);

     
        String[] columns = {
            "Prescription ID",
            "Medicine",
            "Patient",
            "Prescriber",
            "Authorized",
            "Remaining",
            "Status",
            "Action"
        };

        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        prescriptionTable = new JTable(tableModel);
        prescriptionTable.setRowHeight(35);

        JScrollPane scrollPane =
                new JScrollPane(prescriptionTable);


        JPanel contentPanel = new JPanel(
                new BorderLayout(10, 15));
        contentPanel.setOpaque(false);

        contentPanel.add(filterPanel, BorderLayout.NORTH);
        contentPanel.add(scrollPane, BorderLayout.CENTER);

        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(contentPanel, BorderLayout.CENTER);

        add(mainPanel);

    
        addButton.addActionListener(e -> {
            showNewPrescriptionDialog();
        });
    }

   
    private void loadPrescriptions() {

        tableModel.setRowCount(0);

        try {
            for (Prescription p : repository.findAll()) {

                tableModel.addRow(new Object[]{
                    p.getPrescriptionId(),
                    p.getMedicineName(),
                    p.getPatientName(),
                    p.getDoctorName(),
                    p.getAuthorizedQuantity(),
                    p.getRemainingQuantity(),
                    p.getStatus(),
                    "View"
                });
            }

        } catch (IOException e) {
            JOptionPane.showMessageDialog(this,
                    "Error loading prescriptions: "
                    + e.getMessage(),
                    "Loading Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

  
    private void showNewPrescriptionDialog() {

        JTextField patientNameField = new JTextField(20);
        JTextField patientAgeField = new JTextField(20);
        JTextField addressField = new JTextField(20);
        JTextField doctorField = new JTextField(20);
        JTextField prescriptionDateField = new JTextField(20);
        JTextField expiryDateField = new JTextField(20);
        JTextField refillsField = new JTextField(20);
        JTextField quantityField = new JTextField(20);
        JTextField contactField = new JTextField(20);

        prescriptionDateField.setText(
                LocalDate.now().toString());

        JTextArea directionsArea = new JTextArea(3, 20);
        directionsArea.setLineWrap(true);
        directionsArea.setWrapStyleWord(true);

        
        JComboBox<Medicine> medicineCombo =
                new JComboBox<>();

        try {
            List<Medicine> medicines =
                    medicineRepository.findAll();

            for (Medicine medicine : medicines) {

                if (medicine.isPrescriptionRequired()) {
                    medicineCombo.addItem(medicine);
                }
            }

        } catch (IOException e) {
            JOptionPane.showMessageDialog(this,
                    "Could not load medicines: "
                    + e.getMessage(),
                    "Loading Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        medicineCombo.setRenderer(
                new DefaultListCellRenderer() {

            @Override
            public Component getListCellRendererComponent(
                    JList<?> list,
                    Object value,
                    int index,
                    boolean isSelected,
                    boolean cellHasFocus) {

                super.getListCellRendererComponent(
                        list, value, index,
                        isSelected, cellHasFocus);

                if (value instanceof Medicine) {
                    Medicine medicine = (Medicine) value;
                    setText(medicine.getMedicineName());
                } else {
                    setText("No prescription-required medicines found");
                }

                return this;
            }
        });

        if (medicineCombo.getItemCount() == 0) {
            medicineCombo.addItem(null);
        }

        
        JPanel formPanel = new JPanel(
                new GridLayout(0, 2, 10, 10));

        formPanel.add(new JLabel("Patient name:"));
        formPanel.add(patientNameField);

        formPanel.add(new JLabel("Patient age:"));
        formPanel.add(patientAgeField);

        formPanel.add(new JLabel("Address:"));
        formPanel.add(addressField);

        formPanel.add(new JLabel("Prescribing doctor:"));
        formPanel.add(doctorField);

        formPanel.add(new JLabel("Prescription date (YYYY-MM-DD):"));
        formPanel.add(prescriptionDateField);

        formPanel.add(new JLabel("Medicine:"));
        formPanel.add(medicineCombo);

        formPanel.add(new JLabel("Expiry date (YYYY-MM-DD):"));
        formPanel.add(expiryDateField);

        formPanel.add(new JLabel("Refills:"));
        formPanel.add(refillsField);

        formPanel.add(new JLabel("Authorized quantity:"));
        formPanel.add(quantityField);

        formPanel.add(new JLabel("Directions:"));
        formPanel.add(new JScrollPane(directionsArea));

        formPanel.add(new JLabel("Patient contact:"));
        formPanel.add(contactField);

       
        while (true) {

            int result = JOptionPane.showConfirmDialog(
                    this,
                    formPanel,
                    "New prescription record",
                    JOptionPane.OK_CANCEL_OPTION,
                    JOptionPane.PLAIN_MESSAGE
            );

            if (result != JOptionPane.OK_OPTION) {
                return;
            }

            try {

                String patientName =
                        patientNameField.getText().trim();

                String address =
                        addressField.getText().trim();

                String doctor =
                        doctorField.getText().trim();

                String contact =
                        contactField.getText().trim();

                String directions =
                        directionsArea.getText().trim();

                if (patientName.isEmpty()
                        || address.isEmpty()
                        || doctor.isEmpty()
                        || contact.isEmpty()
                        || directions.isEmpty()) {

                    throw new IllegalArgumentException(
                            "Please complete all text fields.");
                }

                int age = Integer.parseInt(
                        patientAgeField.getText().trim());

                int refills = Integer.parseInt(
                        refillsField.getText().trim());

                int quantity = Integer.parseInt(
                        quantityField.getText().trim());

                if (age <= 0 || refills < 0 || quantity <= 0) {
                    throw new IllegalArgumentException(
                            "Age and quantity must be positive. "
                            + "Refills cannot be negative.");
                }

                LocalDate prescriptionDate =
                        LocalDate.parse(
                                prescriptionDateField.getText().trim());

                LocalDate expiryDate =
                        LocalDate.parse(
                                expiryDateField.getText().trim());

                if (expiryDate.isBefore(prescriptionDate)) {
                    throw new IllegalArgumentException(
                            "Expiry date cannot be before "
                            + "the prescription date.");
                }

                Medicine selectedMedicine =
                        (Medicine) medicineCombo.getSelectedItem();

                if (selectedMedicine == null) {
                    throw new IllegalArgumentException(
                            "No prescription-required medicine "
                            + "is available. Add one in Inventory first.");
                }

                String prescriptionId =
                        "PRS-" + System.currentTimeMillis();

                Prescription prescription = new Prescription(
                        prescriptionId,
                        patientName,
                        age,
                        address,
                        contact,
                        doctor,
                        prescriptionDate.toString(),
                        expiryDate.toString(),
                        selectedMedicine.getMedicineName(),
                        quantity,
                        quantity,
                        refills,
                        directions,
                        "Pending"
                );

                boolean saved = repository.save(prescription);

                if (!saved) {
                    throw new IllegalArgumentException(
                            "Prescription ID already exists.");
                }

                JOptionPane.showMessageDialog(this,
                        "Prescription saved for review!",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE);

                loadPrescriptions();
                return;

            } catch (NumberFormatException e) {

                JOptionPane.showMessageDialog(this,
                        "Age, refills, and quantity "
                        + "must contain valid whole numbers.",
                        "Invalid Input",
                        JOptionPane.ERROR_MESSAGE);

            } catch (DateTimeParseException e) {

                JOptionPane.showMessageDialog(this,
                        "Please enter dates using YYYY-MM-DD.",
                        "Invalid Date",
                        JOptionPane.ERROR_MESSAGE);

            } catch (IllegalArgumentException e) {

                JOptionPane.showMessageDialog(this,
                        e.getMessage(),
                        "Invalid Input",
                        JOptionPane.ERROR_MESSAGE);

            } catch (IOException e) {

                JOptionPane.showMessageDialog(this,
                        "Could not save prescription: "
                        + e.getMessage(),
                        "Save Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }
        }
    }
}
