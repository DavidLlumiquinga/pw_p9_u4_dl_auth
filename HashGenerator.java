import org.mindrot.jbcrypt.BCrypt;

public class HashGenerator {
    public static void main(String[] args) {
        String password = "123";
        String hashed = BCrypt.hashpw(password, BCrypt.gensalt());
        System.out.println("Hash para '123': " + hashed);
    }
}