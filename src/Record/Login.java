package Record;

public record Login(String Username, String password) {
    public Login{
        System.out.println("Construtor Dipanggil");
    }

    public Login(String username) {
        this(username,"");
    }
}
