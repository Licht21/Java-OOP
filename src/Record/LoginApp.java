package Record;

public class LoginApp {
    public static void main(String[] args) {
        Login login = new Login("Yusuf");

        System.out.println(login.Username());
        System.out.println(login.password());
        System.out.println(login.hashCode());
        System.out.println(login.toString());
    }
}
