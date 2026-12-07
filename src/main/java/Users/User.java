package Users;

public class User {
    private int id;
    private String username;
    private UserAccess access;

    public User(int id, String username, UserAccess userAccess) {
        this.id = id;
        this.username = username;
        this.access = userAccess;
    }

    public int getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public UserAccess getAccess() {
        return access;
    }
}
