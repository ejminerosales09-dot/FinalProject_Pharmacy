package medistockModel;

import java.util.Objects;


public final class Account {
    private final String username;
    private final String displayName;
    private final String passwordSalt;
    private final String passwordHash;

    public Account(String username, String displayName, String passwordSalt, String passwordHash) {
        this.username = Objects.requireNonNull(username, "username");
        this.displayName = Objects.requireNonNull(displayName, "displayName");
        this.passwordSalt = Objects.requireNonNull(passwordSalt, "passwordSalt");
        this.passwordHash = Objects.requireNonNull(passwordHash, "passwordHash");
    }

    public String getUsername() { return username; }
    public String getDisplayName() { return displayName; }
    public String getPasswordSalt() { return passwordSalt; }
    public String getPasswordHash() { return passwordHash; }

    public String toFileRecord() { return username + "|" + displayName + "|" + passwordSalt + "|" + passwordHash; }

    public static Account fromFileRecord(String record) {
        String[] fields = record.split("\\|", 4);
        if (fields.length != 4) throw new IllegalArgumentException("Invalid account record.");
        return new Account(fields[0], fields[1], fields[2], fields[3]);
    }
}
