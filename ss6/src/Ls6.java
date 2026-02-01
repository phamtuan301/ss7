class User {
    private String id;
    private String username;
    private String password;
    private String email;


    public User(String id, String username, String password, String email) {
        this.id = id;
        this.username = username;
        setPassword(password);
        setEmail(email);
    }


    public String getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }


    public void setUsername(String username) {
        this.username = username;
    }


    public void setPassword(String password) {
        if (password != null && !password.isEmpty()) {
            this.password = password;
        } else {
            System.out.println("Password khong duoc rong!");
        }
    }


    public void setEmail(String email) {
        if (email != null && email.contains("@")) {
            this.email = email;
        } else {
            System.out.println("Email khong hop le!");
        }
    }


    public void displayInfo() {
        System.out.println("ID: " + id);
        System.out.println("Username: " + username);
        System.out.println("Password: ******");
        System.out.println("Email: " + email);
    }
}
public class Ls6 {
    public static void main(String[] args) {
        // User hop le
        User u1 = new User("U01", "admin", "123456", "admin@gmail.com");

        // User co email sai
        User u2 = new User("U02", "guest", "abc", "guestgmail.com");

        // User co password rong
        User u3 = new User("U03", "test", "", "test@gmail.com");

        u1.displayInfo();
        u2.displayInfo();
        u3.displayInfo();

        // Thu cap nhat du lieu sai
        u1.setPassword("");
        u1.setEmail("abc");

        // Cap nhat dung
        u1.setPassword("newpass");
        u1.setEmail("new@gmail.com");

        u1.displayInfo();
    }
}
