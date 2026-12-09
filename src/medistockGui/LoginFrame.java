package medistockGui;

import medistockFile.AccountFileRepository;
import medistockModel.Account;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import java.util.Arrays;
import java.util.Base64;
import javax.swing.BorderFactory;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;


public class LoginFrame extends javax.swing.JFrame {
    static final int PASSWORD_HASH_BYTES = 32;
    static final int PASSWORD_HASH_ITERATIONS = 120_000;

    public LoginFrame() {
        initComponents();
        applyTheme();
        setLocationRelativeTo(null);
        getRootPane().setDefaultButton(signInButton);
        javax.swing.SwingUtilities.invokeLater(() -> usernameField.requestFocusInWindow());
    }

    private void signInButtonActionPerformed(java.awt.event.ActionEvent evt) {
        errorLabel.setText(" ");
        String username = usernameField.getText().trim();
        char[] password = passwordField.getPassword();
        try {
            if (username.isEmpty() || password.length == 0) {
                showError("Enter your username and password.");
                return;
            }
            Account account = authenticate(username, password);
            if (account == null) {
                showError("Incorrect username or password.");
                passwordField.setText("");
                passwordField.requestFocusInWindow();
                return;
            }

            dispose();
            MediStockMain mainWindow = new MediStockMain(account.getDisplayName());
            mainWindow.setLocationRelativeTo(null);
            mainWindow.setVisible(true);
        } catch (IOException | IllegalArgumentException | IllegalStateException
                | NoSuchAlgorithmException | InvalidKeySpecException exception) {
            showError("Could not read data/accounts.txt.");
            passwordField.setText("");
            passwordField.requestFocusInWindow();
        } finally {
            Arrays.fill(password, '\0');
        }
    }

    private Account authenticate(String username, char[] password)
            throws IOException, NoSuchAlgorithmException, InvalidKeySpecException {
        Account account = new AccountFileRepository().findByUsername(username).orElse(null);
        if (account == null) return null;
        byte[] salt = Base64.getDecoder().decode(account.getPasswordSalt());
        byte[] expectedHash = Base64.getDecoder().decode(account.getPasswordHash());
        byte[] enteredHash = hashPassword(password, salt);
        try {
            return MessageDigest.isEqual(expectedHash, enteredHash) ? account : null;
        } finally {
            Arrays.fill(salt, (byte) 0);
            Arrays.fill(expectedHash, (byte) 0);
            Arrays.fill(enteredHash, (byte) 0);
        }
    }

    static byte[] hashPassword(char[] password, byte[] salt)
            throws NoSuchAlgorithmException, InvalidKeySpecException {
        PBEKeySpec specification = new PBEKeySpec(password, salt, PASSWORD_HASH_ITERATIONS,
                PASSWORD_HASH_BYTES * Byte.SIZE);
        try {
            return SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256")
                    .generateSecret(specification).getEncoded();
        } finally {
            specification.clearPassword();
        }
    }

    private void showError(String message) {
        errorLabel.setText(message);
        javax.swing.JOptionPane.showMessageDialog(this, message,
                "Sign in failed", javax.swing.JOptionPane.ERROR_MESSAGE);
    }

 
    public void prefillUsername(String username) {
        usernameField.setText(username);
        passwordField.setText("");
        errorLabel.setText(" ");
        passwordField.requestFocusInWindow();
    }

    private void createAccountButtonActionPerformed(java.awt.event.ActionEvent evt) {
        CreateAccountFrame createAccountFrame = new CreateAccountFrame(this);
        createAccountFrame.setVisible(true);
        setVisible(false);
    }


    private void applyTheme() {
        loginPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(227, 234, 242)),
                BorderFactory.createEmptyBorder(34, 35, 34, 35)));

        instructionLabel.setForeground(new Color(109, 124, 144));

        usernameLabel.setForeground(new Color(24, 40, 61));
        usernameField.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        usernameField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(227, 234, 242)),
                BorderFactory.createEmptyBorder(9, 10, 9, 10)));

        passwordLabel.setForeground(new Color(24, 40, 61));
        passwordField.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        passwordField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(227, 234, 242)),
                BorderFactory.createEmptyBorder(9, 10, 9, 10)));

        errorLabel.setForeground(new Color(196, 71, 82));
        errorLabel.setFont(new Font("Segoe UI", Font.PLAIN, 11));

        signInButton.setBackground(new Color(40, 118, 210));
        signInButton.setForeground(Color.WHITE);
        signInButton.setFont(new Font("Segoe UI", Font.BOLD, 12));
        signInButton.setFocusPainted(false);
        signInButton.setBorderPainted(false);
        signInButton.setOpaque(true);
        signInButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        createAccountButton.setForeground(new Color(40, 118, 210));
        createAccountButton.setFont(new Font("Segoe UI", Font.BOLD, 11));
        createAccountButton.setBorderPainted(false);
        createAccountButton.setContentAreaFilled(false);
        createAccountButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }

   
    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new LoginFrame().setVisible(true));
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        instructionLabel = new javax.swing.JLabel();
        welcomeLabel = new javax.swing.JLabel();
        usernameField = new javax.swing.JTextField();
        usernameLabel = new javax.swing.JLabel();
        passwordLabel = new javax.swing.JLabel();
        signInButton = new javax.swing.JButton();
        createAccountButton = new javax.swing.JButton();
        passwordField = new javax.swing.JPasswordField();
        jToggleButton1 = new javax.swing.JToggleButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("MediStock | Sign in");

        jPanel1.setPreferredSize(new java.awt.Dimension(1050, 550));

        jPanel2.setBackground(new java.awt.Color(23, 53, 109));
        jPanel2.setPreferredSize(new java.awt.Dimension(410, 450));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/mediResources/loginLogo.png"))); // NOI18N

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));

        instructionLabel.setText("Sign in to your pharmacy workspace.");

        welcomeLabel.setFont(new java.awt.Font("Segoe UI", 1, 25)); // NOI18N
        welcomeLabel.setForeground(new java.awt.Color(36, 64, 97));
        welcomeLabel.setText("Welcome back");

        usernameField.setToolTipText("Enter your username");
        usernameField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                usernameFieldActionPerformed(evt);
            }
        });

        usernameLabel.setFont(new java.awt.Font("Segoe UI", 1, 11)); // NOI18N
        usernameLabel.setText("Username");

        passwordLabel.setFont(new java.awt.Font("Segoe UI", 1, 11)); // NOI18N
        passwordLabel.setText("Password");

        signInButton.setText("Sign in   →");
        signInButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                signInButtonActionPerformed(evt);
            }
        });

        createAccountButton.setText("Create account");
        createAccountButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                createAccountButtonActionPerformed(evt);
            }
        });

        passwordField.setText("jPasswordField1");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(passwordField, javax.swing.GroupLayout.PREFERRED_SIZE, 232, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel3Layout.createSequentialGroup()
                            .addGap(18, 18, 18)
                            .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addComponent(signInButton, javax.swing.GroupLayout.PREFERRED_SIZE, 232, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(passwordLabel)
                                    .addComponent(usernameField, javax.swing.GroupLayout.PREFERRED_SIZE, 232, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(usernameLabel)
                                    .addComponent(welcomeLabel)
                                    .addComponent(instructionLabel))))
                        .addGroup(jPanel3Layout.createSequentialGroup()
                            .addGap(78, 78, 78)
                            .addComponent(createAccountButton))))
                .addContainerGap(23, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(welcomeLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(instructionLabel)
                .addGap(18, 18, 18)
                .addComponent(usernameLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(usernameField, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(passwordLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(passwordField, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(signInButton)
                .addGap(18, 18, 18)
                .addComponent(createAccountButton)
                .addContainerGap(15, Short.MAX_VALUE))
        );

        jToggleButton1.setText("jToggleButton1");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addComponent(jLabel1)
                .addContainerGap(876, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(125, 125, 125)
                .addComponent(jToggleButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(203, 203, 203))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(156, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jToggleButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(246, 246, 246))
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, 1050, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 562, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 562, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void usernameFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_usernameFieldActionPerformed
     
    }//GEN-LAST:event_usernameFieldActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton createAccountButton;
    private javax.swing.JLabel instructionLabel;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JToggleButton jToggleButton1;
    private javax.swing.JPasswordField passwordField;
    private javax.swing.JLabel passwordLabel;
    private javax.swing.JButton signInButton;
    private javax.swing.JTextField usernameField;
    private javax.swing.JLabel usernameLabel;
    private javax.swing.JLabel welcomeLabel;
    // End of variables declaration//GEN-END:variables
    
}
