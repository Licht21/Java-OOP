package Exception;

public class ValidationUtil {

    static void Validate(String username, String password) throws ValidationError{
        if(username == null) {
            throw new NullPointerException("username tidak boleh null");
        } else if (username != "Aulia") {
            throw new ValidationError("username salah");
        } else if (password == null) {
            throw new NullPointerException("username tidak boleh null");
        } else if (password != "123") {
            throw new ValidationError("password salah");
        } else {
            System.out.println("Berhasil");
        }
    }

}
