package medistockGui;

import com.formdev.flatlaf.extras.FlatSVGIcon;

import java.awt.Dimension;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

import medistockModel.Medicine;
import medistockModel.MedicineData;
import medistockService.PrescriptionService;

public class Prescription extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Prescription.class.getName());

    private PrescriptionService prescriptionService;

    
    private JButton btnVerify;
    private JButton btnReject;
    private JButton btnDispense;

    public Prescription() {
        initComponents();

        if (java.beans.Beans.isDesignTime()) {
            return;
        }

        prescriptionService = new PrescriptionService();

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(1180, 680));
        setSize(1280, 760);
        setLocationRelativeTo(null);
        installNavigationIcons();
        arrangePrescriptionScreen();
        refreshPrescriptionTable();
    }

    private void installNavigationIcons() {
       btnDashboard.setIcon(new FlatSVGIcon("mediResources/btnDashboard.svg", 20, 20));
       btnPOS.setIcon(new FlatSVGIcon("mediResources/btnPOS.svg", 20, 20));
       btnPrescription.setIcon(new FlatSVGIcon("mediResources/btnPrescription.svg", 20, 20));
       btnInventory.setIcon(new FlatSVGIcon("mediResources/btnInvetoryIcon.svg", 20, 20));
       btnSaleReceipt.setIcon(new FlatSVGIcon("mediResources/rbtReceipt.svg", 20, 20));
    }

   
    public Prescription(String displayName) {
        this();
        if (displayName != null && !displayName.isBlank()) {
            setTitle("MediStock | " + displayName);
        }
    }

  
    private void arrangePrescriptionScreen() {
        jScrollPane2.setViewportView(jPanel7);

       
        jPanel7.remove(jComboBox2);
        jPanel7.remove(jButton3);
        jPanel7.remove(jPanel10);
        jPanel7.remove(jScrollPane3);

        jLabel10.setText("COMPLETED");
        jLabel13.setForeground(new java.awt.Color(0, 102, 102));
        jPanel7.add(jPanel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 6, -1, 65));

        jPanel7.add(jScrollPane3, new org.netbeans.lib.awtextra.AbsoluteConstraints(36, 168, 980, 420));
        jTable1.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);

        jButton4.addActionListener(e -> showAddPrescriptionDialog());

        btnVerify = new JButton("Verify");
        btnReject = new JButton("Reject");
        btnDispense = new JButton("Dispense");
        btnVerify.addActionListener(e -> verifySelectedPrescription());
        btnReject.addActionListener(e -> rejectSelectedPrescription());
        btnDispense.addActionListener(e -> dispenseSelectedPrescription());
        jPanel7.add(btnVerify, new org.netbeans.lib.awtextra.AbsoluteConstraints(600, 136, 90, -1));
        jPanel7.add(btnReject, new org.netbeans.lib.awtextra.AbsoluteConstraints(700, 136, 90, -1));
        jPanel7.add(btnDispense, new org.netbeans.lib.awtextra.AbsoluteConstraints(800, 136, 110, -1));

        jLabel5.setText("Prescription");

        jPanel7.revalidate();
        jPanel7.repaint();
    }


   

    private void btnDashboardActionPerformed(java.awt.event.ActionEvent evt) {
        dispose();
        MediStockMain main = new MediStockMain();
        main.setLocationRelativeTo(null);
        main.setVisible(true);
    }

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {
        dispose();
        Login loginFrame = new Login();
        loginFrame.setLocationRelativeTo(null);
        loginFrame.setVisible(true);
    }

    private void btnPOSActionPerformed(java.awt.event.ActionEvent evt) {
        dispose();
        PointofSaleFrame pos = new PointofSaleFrame();
        pos.setLocationRelativeTo(null);
        pos.setVisible(true);
    }

    private void btnInventoryActionPerformed(java.awt.event.ActionEvent evt) {
        
        JOptionPane.showMessageDialog(this,
                "The Medicine Inventory screen is not available yet.",
                "Not Available", JOptionPane.INFORMATION_MESSAGE);
    }

    private void btnPrescriptionActionPerformed(java.awt.event.ActionEvent evt) {
      
    }

    private void btnSaleReceiptActionPerformed(java.awt.event.ActionEvent evt) {
        SaleReceipt receipt = new SaleReceipt();
        receipt.setLocationRelativeTo(null);
        receipt.setVisible(true);
    }

    private void jTextField1ActionPerformed(java.awt.event.ActionEvent evt) {
       refreshPrescriptionTable();
    }

    private void jComboBox2ActionPerformed(java.awt.event.ActionEvent evt) {
         refreshPrescriptionTable();
    }

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {
        showAddPrescriptionDialog();
    }

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {
        refreshPrescriptionTable();
    }

    private void jComboBox1ActionPerformed(java.awt.event.ActionEvent evt) {
        refreshPrescriptionTable();
    }
    private void refreshPrescriptionTable() {
        if (prescriptionService == null) {
            return;
        }
        try {
            List<medistockModel.Prescription> all =
                    prescriptionService.getAllPrescriptions();
            List<medistockModel.Prescription> shown =
                    prescriptionService.searchPrescriptions(
                            all,
                            jTextField1.getText(),
                            (String) jComboBox1.getSelectedItem());

            DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
            model.setRowCount(0);
            for (medistockModel.Prescription p : shown) {
                model.addRow(new Object[]{
                    p.getPrescriptionId(),
                    p.getPatientName(),
                    p.getMedicineName(),
                    p.getDoctorName(),
                    p.getAuthorizedQuantity(),
                    p.getDispensedQuantity(),
                    p.getRemainingQuantity(),
                    p.getStatus()
                });
            }

           
            jLabel11.setText(String.valueOf(all.size()));
            jLabel16.setText(String.valueOf(prescriptionService.countByStatus(
                    all, medistockModel.Prescription.PENDING_REVIEW)));
            jLabel12.setText(String.valueOf(prescriptionService.countByStatus(
                    all, medistockModel.Prescription.VERIFIED)));
            jLabel13.setText(String.valueOf(prescriptionService.countByStatus(
                    all, medistockModel.Prescription.COMPLETED)));

        } catch (IOException ex) {
            logger.log(java.util.logging.Level.WARNING, "Could not load prescriptions", ex);
            showError("Could not load prescriptions:\n" + ex.getMessage());
        }
    }

    private void initComponents() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

   
    private interface PrescriptionAction {
        void run() throws IOException;
    }

   
    private void runAction(PrescriptionAction action, String successMessage) {
        try {
            action.run();
            refreshPrescriptionTable();
            if (successMessage != null) {
                JOptionPane.showMessageDialog(this, successMessage,
                        "Success", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (IllegalArgumentException | IllegalStateException ex) {
            refreshPrescriptionTable(); // the status may have changed (for example to Expired)
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Action Not Allowed", JOptionPane.WARNING_MESSAGE);
        } catch (IOException ex) {
            logger.log(java.util.logging.Level.WARNING, "Prescription file error", ex);
            showError("A file error happened:\n" + ex.getMessage());
        }
    }

   
    private String getSelectedPrescriptionId() {
        int row = jTable1.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this,
                    "Please select a prescription in the table first.",
                    "No Selection", JOptionPane.INFORMATION_MESSAGE);
            return null;
        }
        return String.valueOf(jTable1.getValueAt(row, 0));
    }

    private void verifySelectedPrescription() {
        String id = getSelectedPrescriptionId();
        if (id == null) {
            return;
        }
        runAction(() -> prescriptionService.verifyPrescription(id),
                "Prescription " + id + " is now Verified.");
    }

    private void rejectSelectedPrescription() {
        String id = getSelectedPrescriptionId();
        if (id == null) {
            return;
        }
        int answer = JOptionPane.showConfirmDialog(this,
                "Reject prescription " + id + "?",
                "Confirm Reject", JOptionPane.YES_NO_OPTION);
        if (answer != JOptionPane.YES_OPTION) {
            return;
        }
        runAction(() -> prescriptionService.rejectPrescription(id),
                "Prescription " + id + " was rejected.");
    }

    private void dispenseSelectedPrescription() {
        String id = getSelectedPrescriptionId();
        if (id == null) {
            return;
        }
        String remaining = String.valueOf(
                jTable1.getValueAt(jTable1.getSelectedRow(), 6));

        String input = JOptionPane.showInputDialog(this,
                "Quantity to dispense (remaining: " + remaining + "):",
                remaining);
        if (input == null) {
            return; // Cancel
        }

        int quantity;
        try {
            quantity = Integer.parseInt(input.trim());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Please enter a whole number.",
                    "Invalid Quantity", JOptionPane.WARNING_MESSAGE);
            return;
        }

        runAction(() -> prescriptionService.dispenseMedicine(id, quantity),
                quantity + " dispensed for prescription " + id + ".");
    }

   

    private void showAddPrescriptionDialog() {
        List<Medicine> medicines = MedicineData.getDefaultMedicines();

        javax.swing.JTextField txtId = new javax.swing.JTextField(18);
        javax.swing.JTextField txtPatient = new javax.swing.JTextField();
        javax.swing.JTextField txtAge = new javax.swing.JTextField();
        javax.swing.JTextField txtAddress = new javax.swing.JTextField();
        javax.swing.JTextField txtContact = new javax.swing.JTextField();
        javax.swing.JTextField txtDoctor = new javax.swing.JTextField();
        javax.swing.JTextField txtPrescribed = new javax.swing.JTextField(LocalDate.now().toString());
        javax.swing.JTextField txtExpiry = new javax.swing.JTextField(LocalDate.now().plusDays(30).toString());
        javax.swing.JComboBox<String> cmbMedicine = new javax.swing.JComboBox<>();
        javax.swing.JTextField txtQuantity = new javax.swing.JTextField();
        javax.swing.JTextField txtRefills = new javax.swing.JTextField("0");
        javax.swing.JTextField txtDirections = new javax.swing.JTextField();

        for (Medicine m : medicines) {
            cmbMedicine.addItem(m.getMedicineId() + " - " + m.getDisplayName()
                    + " (" + m.getGenericName() + ")");
        }

        javax.swing.JPanel panel = new javax.swing.JPanel(
                new java.awt.GridLayout(0, 2, 8, 8));
        addRow(panel, "Prescription ID", txtId);
        addRow(panel, "Patient Name", txtPatient);
        addRow(panel, "Patient Age", txtAge);
        addRow(panel, "Patient Address", txtAddress);
        addRow(panel, "Patient Contact", txtContact);
        addRow(panel, "Prescribing Doctor", txtDoctor);
        addRow(panel, "Prescription Date (yyyy-MM-dd)", txtPrescribed);
        addRow(panel, "Expiry Date (yyyy-MM-dd)", txtExpiry);
        addRow(panel, "Medicine", cmbMedicine);
        addRow(panel, "Authorized Quantity", txtQuantity);
        addRow(panel, "Refills", txtRefills);
        addRow(panel, "Directions", txtDirections);

        
        while (true) {
            int result = JOptionPane.showConfirmDialog(this, panel,
                    "Add New Prescription",
                    JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
            if (result != JOptionPane.OK_OPTION) {
                return;
            }

            try {
                Medicine medicine = medicines.get(cmbMedicine.getSelectedIndex());

                medistockModel.Prescription prescription =
                        new medistockModel.Prescription(
                                txtId.getText().trim(),
                                txtPatient.getText().trim(),
                                parseWholeNumber(txtAge.getText(), "Patient age"),
                                txtAddress.getText().trim(),
                                txtContact.getText().trim(),
                                txtDoctor.getText().trim(),
                                LocalDate.parse(txtPrescribed.getText().trim()),
                                LocalDate.parse(txtExpiry.getText().trim()),
                                medicine.getMedicineId(),
                                medicine.getDisplayName(),
                                parseWholeNumber(txtQuantity.getText(), "Authorized quantity"),
                                0,
                                parseWholeNumber(txtRefills.getText(), "Refills"),
                                txtDirections.getText().trim(),
                                medistockModel.Prescription.PENDING_REVIEW);

                prescriptionService.addPrescription(prescription);
                refreshPrescriptionTable();
                JOptionPane.showMessageDialog(this,
                        "Prescription saved. Status: Pending Review.",
                        "Success", JOptionPane.INFORMATION_MESSAGE);
                return;

            } catch (DateTimeParseException ex) {
                JOptionPane.showMessageDialog(this,
                        "Use yyyy-MM-dd for dates, for example 2026-12-31.",
                        "Invalid Date", JOptionPane.WARNING_MESSAGE);
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(),
                        "Invalid Input", JOptionPane.WARNING_MESSAGE);
            } catch (IOException ex) {
                logger.log(java.util.logging.Level.WARNING, "Could not save prescription", ex);
                showError("Could not save the prescription:\n" + ex.getMessage());
                return;
            }
        }
    }

    private void addRow(javax.swing.JPanel panel, String label, java.awt.Component field) {
        panel.add(new javax.swing.JLabel(label));
        panel.add(field);
    }

    private int parseWholeNumber(String text, String fieldName) {
        try {
            return Integer.parseInt(text.trim());
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException(fieldName + " must be a whole number.");
        }
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
    }

   
    private javax.swing.JButton btnDashboard;
    private javax.swing.JButton btnInventory;
    private javax.swing.JButton btnPOS;
    private javax.swing.JButton btnPrescription;
    private javax.swing.JButton btnSaleReceipt;
    private javax.swing.JPanel contentPanel;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JComboBox<String> jComboBox2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel11;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JLabel lblWorkspace;
    private javax.swing.JPanel pnlDashboard;
    private javax.swing.JPanel sidebarPanel;
    private javax.swing.JPanel topbarPanel;
   
}