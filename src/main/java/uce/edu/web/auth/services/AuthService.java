package uce.edu.web.auth.services;

import org.mindrot.jbcrypt.BCrypt;
import uce.edu.web.auth.entities.Usuario;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class AuthService {
    public Usuario authenticate(String username, String password) {
        System.out.println("Authenticating user: " + username + " with password: " + password);
        Usuario user = Usuario.find("username", username).firstResult();
        System.out.println("User found: " + (user != null ? user.username + " " + user.password : "null"));
        if (user != null && password.equals(user.password)) {
            System.out.println("Authentication successful");
            return user;  // Retorna usuario si credenciales ok
        }
        System.out.println("Authentication failed");
        return null;  // Fallo
    }
}