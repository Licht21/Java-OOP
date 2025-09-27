package Exception;

public class LoginApp {
    public static void main(String[] args) {
        try{
            ValidationUtil.Validate("Aulia","123");
        } catch (ValidationError | NullPointerException e) {
            System.out.println(e.getMessage());
        } finally {
            System.out.println("Selesai");
        }
    }
}
