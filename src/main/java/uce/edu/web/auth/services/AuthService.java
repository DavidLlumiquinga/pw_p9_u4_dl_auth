package uce.edu.web.auth.services;

import uce.edu.web.auth.entities.Usuario;
import uce.edu.web.auth.infraestructure.UsuarioRepository;
import uce.edu.web.auth.interfaces.TokenResponse;

import java.time.Duration;
import java.util.List;
import java.util.Optional;

import io.smallrye.jwt.build.Jwt;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class AuthService {

    @Inject
    private UsuarioRepository usuarioRepository;

    public TokenResponse authenticate(String username, String password, String role) {
        // 1. Buscar usuario en BD
        Optional<Usuario> usuarioOpt = usuarioRepository.buscarPorUsername(username);
        
        if (usuarioOpt.isEmpty()) {
            throw new RuntimeException("Usuario no encontrado");
        }
        
        Usuario usuario = usuarioOpt.get();
        
        // 2. Validar contraseña (sin encriptación por ahora)
        if (!usuario.password.equals(password)) {
            throw new RuntimeException("Contraseña incorrecta");
        }

        if (role == null || !usuario.rol.equals(role)) {
            throw new RuntimeException("Rol inválido");
        }
        
        // 3. Generar JWT con la clave privada
        long expiresAt = System.currentTimeMillis() + Duration.ofHours(24).toMillis();
        
        String token = Jwt.issuer("matricula-auth")
                .audience("matricula")
                .subject(usuario.username)
                .claim("user", usuario.username)
                .claim("groups", List.of(usuario.rol))
                .expiresAt(expiresAt / 1000)
                .sign();
        
        // 4. Retornar respuesta
        return new TokenResponse(token, expiresAt, usuario.rol);
    }
}