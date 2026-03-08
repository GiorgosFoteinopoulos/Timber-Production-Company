package models;

public abstract class User {
    private int userId;
    private String username;
    private String password;
    private String fullName;

    public User(int userId, String username, String password, String fullName) {
        if (username == null || username.isBlank())
            throw new IllegalArgumentException("Username cannot be blank.");
        if (password == null || password.length() < 4)
            throw new IllegalArgumentException("Password must be at least 4 characters.");

        this.userId = userId;
        this.username = username.trim();
        this.password = password.trim();
        this.fullName = fullName.trim();
    }

    public boolean login(String username, String password) {
        return this.username.equals(username) && this.password.equals(password);
    }

    public int getUserId() {
        return userId;
    }

    public String getUsername() {
        return username;
    }

    public String getFullName() {
        return fullName;
    }

    public abstract String getRole();

    @Override
    public String toString() {
        return "[" + getRole() + "] " + username + " (" + fullName + ")";
    }
}
