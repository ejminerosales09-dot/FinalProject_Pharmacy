package medistockFile;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.List;
import java.util.Optional;
import medistockModel.Account;

/** Reads and writes account records in data/accounts.txt. */
public final class AccountFileRepository {
    private static final Path ACCOUNT_FILE = Path.of("data", "accounts.txt");
    private final Object fileLock = new Object();

    public AccountFileRepository() {
        try { ensureStorage(); }
        catch (IOException exception) { throw new IllegalStateException("Could not prepare data/accounts.txt.", exception); }
    }

    public Optional<Account> findByUsername(String username) throws IOException {
        synchronized (fileLock) {
            return readAccounts().stream().filter(account -> account.getUsername().equalsIgnoreCase(username)).findFirst();
        }
    }

    /** Saves an account only when no account uses the same username. */
    public boolean saveIfUsernameAvailable(Account account) throws IOException {
        synchronized (fileLock) {
            boolean exists = readAccounts().stream().anyMatch(saved -> saved.getUsername().equalsIgnoreCase(account.getUsername()));
            if (exists) return false;
            Files.writeString(ACCOUNT_FILE, account.toFileRecord() + System.lineSeparator(), StandardCharsets.UTF_8, StandardOpenOption.APPEND);
            return true;
        }
    }

    private List<Account> readAccounts() throws IOException {
        ensureStorage();
        return Files.readAllLines(ACCOUNT_FILE, StandardCharsets.UTF_8).stream().map(String::trim)
                .filter(line -> !line.isEmpty() && !line.startsWith("#")).map(Account::fromFileRecord).toList();
    }

    private void ensureStorage() throws IOException {
        Files.createDirectories(ACCOUNT_FILE.getParent());
        if (Files.notExists(ACCOUNT_FILE)) Files.createFile(ACCOUNT_FILE);
    }
}
