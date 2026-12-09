package medistockGui;

import medistockFile.AccountFileRepository;
import medistockModel.Account;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.InvalidKeySpecException;
import java.util.Arrays;
import java.util.Base64;
import javax.swing.BorderFactory;

public class CreateAccountFrame extends javax.swing.JFrame {
    private final Login loginFrame;
    private final SecureRandom secureRandom = new SecureRandom();


    public CreateAccountFrame() {
        this(null);
    }

    public CreateAccountFrame(Login loginFrame) {
        this.loginFrame = loginFrame;
        initComponents();
        setIconImage(new javax.swing.ImageIcon(getClass().getResource("/mediResources/MediStockLogo.png")).getImage());
        setupPlaceholders();
 
        setMinimumSize(new Dimension(820, 540));
        setLocationRelativeTo(null);
        getRootPane().setDefaultButton(createButton);
    }

    private void returnToLogin() {
        if (loginFrame == null) {
            new Login().setVisible(true);
        } else {
            loginFrame.setVisible(true);
            loginFrame.toFront();
        }
        dispose();
    }

    private void setupPlaceholders() {
        usernameField.setText("Username");
        usernameField.setForeground(Color.GRAY);
        usernameField.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent event) {
                if (usernameField.getText().equals("Username")) {
                    usernameField.setText("");
                    usernameField.setForeground(Color.BLACK);
                }
            }

            @Override
            public void focusLost(FocusEvent event) {
                if (usernameField.getText().trim().isEmpty()) {
                    usernameField.setText("Username");
                    usernameField.setForeground(Color.GRAY);
                }
            }
        });
        setupPasswordPlaceholder(passwordField);
        setupPasswordPlaceholder(confirmPasswordField);
    }

    private void setupPasswordPlaceholder(javax.swing.JPasswordField field) {
        field.setText("Password");
        field.setForeground(Color.GRAY);
        field.setEchoChar((char) 0);
        field.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent event) {
                if (isPasswordPlaceholder(field)) {
                    field.setText("");
                    field.setForeground(Color.BLACK);
                    field.setEchoChar('\u2022');
                }
            }

            @Override
            public void focusLost(FocusEvent event) {
                if (field.getPassword().length == 0) {
                    field.setEchoChar((char) 0);
                    field.setText("Password");
                    field.setForeground(Color.GRAY);
                }
            }
        });
    }

    private boolean isPasswordPlaceholder(javax.swing.JPasswordField field) {
        return Arrays.equals(field.getPassword(), "Password".toCharArray());
    }

   

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new CreateAccountFrame().setVisible(true));
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        formPanel = new javax.swing.JPanel();
        formTitleLabel = new javax.swing.JLabel();
        usernameLabel = new javax.swing.JLabel();
        usernameField = new javax.swing.JTextField();
        passwordLabel = new javax.swing.JLabel();
        passwordField = new javax.swing.JPasswordField();
        confirmPasswordLabel = new javax.swing.JLabel();
        confirmPasswordField = new javax.swing.JPasswordField();
        statusLabel = new javax.swing.JLabel();
        createButton = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);
        setTitle("MediStock | Create account");

        jPanel1.setBackground(new java.awt.Color(23, 53, 109));

        formPanel.setBackground(new java.awt.Color(255, 255, 255));

        formTitleLabel.setFont(new java.awt.Font("Segoe UI Black", 0, 18)); // NOI18N
        formTitleLabel.setText("Create account");

        usernameLabel.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        usernameLabel.setText("Username");

        passwordLabel.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        passwordLabel.setText("Password");

        confirmPasswordLabel.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        confirmPasswordLabel.setText("Confirm password");

        confirmPasswordField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                confirmPasswordFieldActionPerformed(evt);
            }
        });

        statusLabel.setText(" ");

        createButton.setBackground(new java.awt.Color(51, 153, 255));
        createButton.setText("Create account");
        createButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                createButtonActionPerformed(evt);
            }
        });

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N
        jLabel1.setText("Create a username and password for MediStock");

        jButton1.setForeground(new java.awt.Color(51, 102, 255));
        jButton1.setText("Sign in");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jLabel2.setText("Already have an account?");

        javax.swing.GroupLayout formPanelLayout = new javax.swing.GroupLayout(formPanel);
        formPanel.setLayout(formPanelLayout);
        formPanelLayout.setHorizontalGroup(
            formPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(formPanelLayout.createSequentialGroup()
                .addGap(68, 68, 68)
                .addGroup(formPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(confirmPasswordField)
                    .addComponent(formTitleLabel)
                    .addComponent(usernameLabel)
                    .addComponent(usernameField)
                    .addComponent(passwordLabel)
                    .addComponent(confirmPasswordLabel)
                    .addComponent(passwordField)
                    .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, formPanelLayout.createSequentialGroup()
                        .addGroup(formPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(createButton, javax.swing.GroupLayout.PREFERRED_SIZE, 229, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(formPanelLayout.createSequentialGroup()
                                .addGap(16, 16, 16)
                                .addComponent(jLabel2)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jButton1)))
                        .addGap(9, 9, 9)))
                .addGap(19, 19, 19)
                .addComponent(statusLabel)
                .addContainerGap(54, Short.MAX_VALUE))
        );
        formPanelLayout.setVerticalGroup(
            formPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(formPanelLayout.createSequentialGroup()
                .addGroup(formPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(formPanelLayout.createSequentialGroup()
                        .addGap(315, 315, 315)
                        .addComponent(statusLabel))
                    .addGroup(formPanelLayout.createSequentialGroup()
                        .addGap(44, 44, 44)
                        .addComponent(formTitleLabel)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel1)
                        .addGap(9, 9, 9)
                        .addComponent(usernameLabel)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(usernameField, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(passwordLabel)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(passwordField, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(26, 26, 26)
                        .addComponent(confirmPasswordLabel)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(confirmPasswordField, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(23, 23, 23)
                        .addComponent(createButton)))
                .addGap(18, 18, 18)
                .addGroup(formPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton1)
                    .addComponent(jLabel2))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(318, 318, 318)
                .addComponent(formPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(363, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(68, 68, 68)
                .addComponent(formPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(106, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void createButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_createButtonActionPerformed
        String username = usernameField.getText().trim();
        char[] password = passwordField.getPassword();
        char[] confirmedPassword = confirmPasswordField.getPassword();
        try {
            if (username.isEmpty() || username.equals("Username")) {
                showError("Please enter a username.");
                return;
            } else if (username.length() < 3 || username.length() > 12) {
                showError("Please enter a username with 3 to 12 characters.");
                return;
            } else if (!username.matches("[A-Za-z0-9_.-]+")) {
                showError("Username must not contain spaces or special characters.");
                return;
            } else if (password.length == 0 || Arrays.equals(password, "Password".toCharArray())) {
                showError("Please enter a password.");
                return;
            } else if (password.length < 8 || password.length > 12) {
                showError("Please enter a password with 8 to 12 characters.");
                return;
            } else if (confirmedPassword.length == 0
                    || Arrays.equals(confirmedPassword, "Password".toCharArray())) {
                showError("Please confirm the password.");
                return;
            } else if (!Arrays.equals(password, confirmedPassword)) {
                showError("Passwords do not match.");
                return;
            }

            if (!saveAccount(username, password)) {
                showError("That username is already in use.");
                return;
            }
            javax.swing.JOptionPane.showMessageDialog(this,
                    "Account created. You can now sign in with " + username + ".",
                    "MediStock", javax.swing.JOptionPane.INFORMATION_MESSAGE);
            if (loginFrame != null) loginFrame.prefillUsername(username);
            returnToLogin();
        } catch (IOException | IllegalArgumentException | IllegalStateException
                | NoSuchAlgorithmException | InvalidKeySpecException exception) {
            showError("Could not save the account to data/accounts.txt.");
        } finally {
            Arrays.fill(password, '\0');
            Arrays.fill(confirmedPassword, '\0');
        }
    }//GEN-LAST:event_createButtonActionPerformed

    private boolean saveAccount(String username, char[] password)
            throws IOException, NoSuchAlgorithmException, InvalidKeySpecException {
        byte[] salt = new byte[16];
        byte[] passwordHash = null;
        secureRandom.nextBytes(salt);
        try {
            passwordHash = Login.hashPassword(password, salt);
            Account account = new Account(username, username,
                    Base64.getEncoder().encodeToString(salt),
                    Base64.getEncoder().encodeToString(passwordHash));
            return new AccountFileRepository().saveIfUsernameAvailable(account);
        } finally {
            Arrays.fill(salt, (byte) 0);
            if (passwordHash != null) Arrays.fill(passwordHash, (byte) 0);
        }
    }

    private void showError(String message) {
        javax.swing.JOptionPane.showMessageDialog(this, message,
                "Unable to create account", javax.swing.JOptionPane.ERROR_MESSAGE);
    }

    private void confirmPasswordFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_confirmPasswordFieldActionPerformed
        createButtonActionPerformed(evt);
    }//GEN-LAST:event_confirmPasswordFieldActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        returnToLogin();
    }//GEN-LAST:event_jButton1ActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPasswordField confirmPasswordField;
    private javax.swing.JLabel confirmPasswordLabel;
    private javax.swing.JButton createButton;
    private javax.swing.JPanel formPanel;
    private javax.swing.JLabel formTitleLabel;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPasswordField passwordField;
    private javax.swing.JLabel passwordLabel;
    private javax.swing.JLabel statusLabel;
    private javax.swing.JTextField usernameField;
    private javax.swing.JLabel usernameLabel;
    // End of variables declaration//GEN-END:variables
    
}
