class Account {
    String username;
    private String password;
    String email;
    public Account(String username, String password, String email) {
        this.username = username;
        this.password = password;
        this.email = email;
    }
    public void changePassword(String newPassword) {
        this.password = newPassword;
        System.out.println("Doi mat khau thanh cong");
    }
    public void displayInfor () {
        System.out.println("username:" + username);
        System.out.println("password: "+"      ");
        System.out.println("email:" + email);
    }
}
public class Ls2 {
    public static void main(String[] args) {
        Account account = new Account("admin", "admin", "admin@gmail.com");
        account.displayInfor();
        account.changePassword("admin123");
        account.displayInfor();
    }
}
