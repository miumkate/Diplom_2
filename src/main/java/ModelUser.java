
public class ModelUser {

    private String email;
    private String password;
    private String name;


    public ModelUser(String email, String password, String username) {
        this.email = email;
        this.password = password;
        this.name = username;
    }

    public ModelUser() {
    }

    public ModelUser(String email, String username) {
        this.email = email;
        this.name = username;
    }

}
