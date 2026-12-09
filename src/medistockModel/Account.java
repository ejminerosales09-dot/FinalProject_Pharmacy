package medistockModel;

import java.util.Objects;


public final class Account {
    private final String username;
    private final String displayName;
    private final String passwordSalt;
    private final String passwordHash;
    private final String role;

    public Account(String username, String displayName, String passwordSalt, String passwordHash) {
        this(username, displayName, passwordSalt, passwordHash, "STAFF");
    }

    public Account(String username, String displayName, String passwordSalt, String passwordHash, String role) {
        this.username = Objects.requireNonNull(username, "username");
        this.displayName = Objects.requireNonNull(displayName, "displayName");
        this.passwordSalt = Objects.requireNonNull(passwordSalt, "passwordSalt");
        this.passwordHash = Objects.requireNonNull(passwordHash, "passwordHash");
        this.role = Objects.requireNonNull(role, "role");
    }

    public String getUsername() { return username; }
    public String getDisplayName() { return displayName; }
    public String getPasswordSalt() { return passwordSalt; }
    public String getPasswordHash() { return passwordHash; }
    public String getRole() { return role; }

    public String toFileRecord() { return username + "|" + displayName + "|" + passwordSalt + "|" + passwordHash + "|" + role; }

    public static Account fromFileRecord(String record) {
        String[] fields = record.split("\\|", 5);
        if (fields.length != 4 && fields.length != 5) throw new IllegalArgumentException("Invalid account record.");
        return fields.length == 4
                ? new Account(fields[0], fields[1], fields[2], fields[3])
                : new Account(fields[0], fields[1], fields[2], fields[3], fields[4]);
    }
}
