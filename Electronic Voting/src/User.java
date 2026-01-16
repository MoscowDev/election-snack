public class User {
    private String name;
    private String email;
    private String password;
    private String userID;

    public User(String name, String email, String password, String userID) {
        this.name = name;
        this.email = email;
        this.password = password;
        this.userID = userID;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getUserID() {
        return userID;
    }

    public String getPassword() {
        return password;
    }
}
