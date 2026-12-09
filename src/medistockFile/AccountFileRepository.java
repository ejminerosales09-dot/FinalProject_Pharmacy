package medistockFile;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.InvalidKeySpecException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import medistockModel.Account;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public final class AccountFileRepository {
    private static final Path ACCOUNT_FILE = Path.of("data", "accounts.txt");
    private static final Object FILE_LOCK = new Object();
    public static final String ADMIN_USERNAME = "admin";
    public static final String ADMIN_PASSWORD = "admin123";
    public static final String PHARMACY_USERNAME = "pharmacy";
    public static final String PHARMACY_PASSWORD = "pharmacy123";
    private static final SecureRandom RANDOM = new SecureRandom();

    public static void initFile() throws IOException {
        synchronized (FILE_LOCK) {
            Files.createDirectories(ACCOUNT_FILE.getParent());
            if (Files.notExists(ACCOUNT_FILE)) {
                Files.createFile(ACCOUNT_FILE);
            }
            seedAccountIfMissing(ADMIN_USERNAME, "MediStock Admin", ADMIN_PASSWORD, "ADMIN");
            seedAccountIfMissing(PHARMACY_USERNAME, "Pharmacy", PHARMACY_PASSWORD, "PHARMACIST");
            ensureAccountRole(ADMIN_USERNAME, "ADMIN");
            ensureAccountRole(PHARMACY_USERNAME, "PHARMACIST");
        }
    }

    private static void ensureAccountRole(String username, String role) throws IOException {
        List<String> lines = Files.readAllLines(ACCOUNT_FILE, StandardCharsets.UTF_8);
        boolean changed = false;

        for (int i = 0; i < lines.size(); i++) {
            String[] fields = lines.get(i).split("\\|", -1);
            if (fields.length < 4 || !fields[0].equalsIgnoreCase(username)) {
                continue;
            }

            if (fields.length == 4) {
                fields = java.util.Arrays.copyOf(fields, 5);
            }
            if (!role.equalsIgnoreCase(fields[4])) {
                fields[4] = role;
                lines.set(i, String.join("|", fields));
                changed = true;
            }
            break;
        }

        if (changed) {
            Files.write(ACCOUNT_FILE, lines, StandardCharsets.UTF_8);
        }
    }

    private static void seedAccountIfMissing(String username, String displayName, String password, String role)
            throws IOException {
        for (String line : Files.readAllLines(ACCOUNT_FILE, StandardCharsets.UTF_8)) {
            if (!line.isBlank() && Account.fromFileRecord(line.trim()).getUsername()
                    .equalsIgnoreCase(username)) {
                return;
            }
        }
        byte[] salt = new byte[16];
        byte[] hash = null;
        RANDOM.nextBytes(salt);
        try {
            hash = hashPassword(password.toCharArray(), salt);
            Account account = new Account(username, displayName,
                    java.util.Base64.getEncoder().encodeToString(salt),
                    java.util.Base64.getEncoder().encodeToString(hash), role);
            Files.writeString(ACCOUNT_FILE, account.toFileRecord() + System.lineSeparator(),
                    StandardCharsets.UTF_8, StandardOpenOption.APPEND);
        } catch (NoSuchAlgorithmException | InvalidKeySpecException exception) {
            throw new IOException("Could not initialize predefined accounts.", exception);
        } finally {
            java.util.Arrays.fill(salt, (byte) 0);
            if (hash != null) java.util.Arrays.fill(hash, (byte) 0);
        }
    }

    private static byte[] hashPassword(char[] password, byte[] salt)
            throws NoSuchAlgorithmException, InvalidKeySpecException {
        PBEKeySpec specification = new PBEKeySpec(password, salt, 120_000, 256);
        try {
            return SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256")
                    .generateSecret(specification).getEncoded();
        } finally {
            specification.clearPassword();
            java.util.Arrays.fill(password, '\0');
        }
    }

    public Optional<Account> findByUsername(String username) throws IOException {
        synchronized (FILE_LOCK) {
            for (Account account : readAccounts()) {
                if (account.getUsername().equalsIgnoreCase(username)) {
                    return Optional.of(account);
                }
            }
            return Optional.empty();
        }
    }

    public boolean saveIfUsernameAvailable(Account account) throws IOException {
        synchronized (FILE_LOCK) {
            for (Account savedAccount : readAccounts()) {
                if (savedAccount.getUsername().equalsIgnoreCase(account.getUsername())) {
                    return false;
                }
            }
            Files.writeString(ACCOUNT_FILE, account.toFileRecord() + System.lineSeparator(),
                    StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
            return true;
        }
    }

    private List<Account> readAccounts() throws IOException {
        initFile();
        List<Account> accounts = new ArrayList<>();
        for (String line : Files.readAllLines(ACCOUNT_FILE, StandardCharsets.UTF_8)) {
            line = line.trim();
            if (!line.isEmpty() && !line.startsWith("#")) {
                accounts.add(Account.fromFileRecord(line));
            }
        }
        return accounts;
    }
}
