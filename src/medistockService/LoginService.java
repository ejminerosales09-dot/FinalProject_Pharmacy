package medistockService;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.InvalidKeySpecException;
import java.util.Arrays;
import java.util.Base64;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import medistockFile.AccountFileRepository;
import medistockModel.Account;

//Authentication and account registration logic for the Swing forms. 
//Temporary for now
public final class LoginService {
    private static final int SALT_BYTES = 16;
    private static final int HASH_BYTES = 32;
    private static final int ITERATIONS = 120_000;
    private final AccountFileRepository accountRepository;
    private final SecureRandom secureRandom = new SecureRandom();

    public LoginService() { accountRepository = new AccountFileRepository(); }

    public LoginResult authenticate(String username, char[] password) {
        String cleanUsername = username == null ? "" : username.trim();
        try {
            if (cleanUsername.isEmpty() || password == null || password.length == 0) return LoginResult.failure("Enter your username and password.");
            Account account = accountRepository.findByUsername(cleanUsername).orElse(null);
            if (account == null) return LoginResult.failure("Incorrect username or password.");
            byte[] salt = Base64.getDecoder().decode(account.getPasswordSalt());
            byte[] expectedHash = Base64.getDecoder().decode(account.getPasswordHash());
            byte[] enteredHash = hashPassword(password, salt);
            boolean matched = MessageDigest.isEqual(expectedHash, enteredHash);
            Arrays.fill(enteredHash, (byte) 0);
            return matched ? LoginResult.success(account.getDisplayName()) : LoginResult.failure("Incorrect username or password.");
        } catch (Exception exception) {
            return LoginResult.failure("Could not read data/accounts.txt.");
        } finally {
            if (password != null) Arrays.fill(password, '\0');
        }
    }

    public RegistrationResult register(String username, char[] password, char[] confirmedPassword) {
        String cleanUsername = username == null ? "" : username.trim();
        try {
            String validationMessage = validate(cleanUsername, password, confirmedPassword);
            if (validationMessage != null) return RegistrationResult.failure(validationMessage);
            byte[] salt = new byte[SALT_BYTES]; secureRandom.nextBytes(salt);
            byte[] hash = hashPassword(password, salt);
            Account account = new Account(cleanUsername, cleanUsername, Base64.getEncoder().encodeToString(salt), Base64.getEncoder().encodeToString(hash));
            Arrays.fill(salt, (byte) 0); Arrays.fill(hash, (byte) 0);
            if (!accountRepository.saveIfUsernameAvailable(account)) return RegistrationResult.failure("That username is already in use.");
            return RegistrationResult.success(cleanUsername);
        } catch (Exception exception) {
            return RegistrationResult.failure("Could not save the account to data/accounts.txt.");
        } finally {
            if (password != null) Arrays.fill(password, '\0');
            if (confirmedPassword != null) Arrays.fill(confirmedPassword, '\0');
        }
    }

    private String validate(String username, char[] password, char[] confirmedPassword) {
        if (username.isEmpty() || password == null || confirmedPassword == null || password.length == 0 || confirmedPassword.length == 0) return "Complete every field.";
        if (username.contains("|")) return "Username cannot contain the | character.";
        if (!username.matches("[A-Za-z0-9_.-]{3,30}")) return "Username needs 3 to 30 letters, numbers, dots, dashes, or underscores.";
        if (password.length < 8) return "Password must have at least 8 characters.";
        return Arrays.equals(password, confirmedPassword) ? null : "Passwords do not match.";
    }

    private byte[] hashPassword(char[] password, byte[] salt) throws NoSuchAlgorithmException, InvalidKeySpecException {
        PBEKeySpec specification = new PBEKeySpec(password, salt, ITERATIONS, HASH_BYTES * Byte.SIZE);
        try { return SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(specification).getEncoded(); }
        finally { specification.clearPassword(); }
    }

    public static final class LoginResult {
        private final boolean successful; private final String displayName; private final String message;
        private LoginResult(boolean successful, String displayName, String message) { this.successful = successful; this.displayName = displayName; this.message = message; }
        public static LoginResult success(String displayName) { return new LoginResult(true, displayName, ""); }
        public static LoginResult failure(String message) { return new LoginResult(false, "", message); }
        public boolean isSuccessful() { return successful; }
        public String getDisplayName() { return displayName; }
        public String getMessage() { return message; }
    }

    public static final class RegistrationResult {
        private final boolean successful; private final String username; private final String message;
        private RegistrationResult(boolean successful, String username, String message) { this.successful = successful; this.username = username; this.message = message; }
        public static RegistrationResult success(String username) { return new RegistrationResult(true, username, ""); }
        public static RegistrationResult failure(String message) { return new RegistrationResult(false, "", message); }
        public boolean isSuccessful() { return successful; }
        public String getUsername() { return username; }
        public String getMessage() { return message; }
    }
}
