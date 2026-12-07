package medistockFile;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import medistockModel.Account;

public final class AccountFileRepository {
    private static final Path ACCOUNT_FILE = Path.of("data", "accounts.txt");
    private static final Object FILE_LOCK = new Object();

    public AccountFileRepository() {
        try {
            createAccountFile();
        } catch (IOException e) {
            throw new IllegalStateException("Could not create the account file.", e);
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

            String record = account.toFileRecord() + System.lineSeparator();
            Files.writeString(ACCOUNT_FILE, record, StandardCharsets.UTF_8, StandardOpenOption.APPEND);
            return true;
        }
    }

    private List<Account> readAccounts() throws IOException {
        createAccountFile();
        List<Account> accounts = new ArrayList<>();

        for (String line : Files.readAllLines(ACCOUNT_FILE, StandardCharsets.UTF_8)) {
            line = line.trim();
            if (!line.isEmpty() && !line.startsWith("#")) {
                accounts.add(Account.fromFileRecord(line));
            }
        }

        return accounts;
    }

    private void createAccountFile() throws IOException {
        Files.createDirectories(ACCOUNT_FILE.getParent());
        if (Files.notExists(ACCOUNT_FILE)) {
            Files.createFile(ACCOUNT_FILE);
        }
    }
}
