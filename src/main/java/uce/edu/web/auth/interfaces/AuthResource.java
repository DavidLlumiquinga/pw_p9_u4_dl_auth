package uce.edu.web.auth.interfaces;

import java.time.Instant;
import java.util.Set;

import io.quarkus.runtime.annotations.RegisterForReflection;
import io.smallrye.jwt.build.Jwt;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import uce.edu.web.auth.entities.Usuario;
import uce.edu.web.auth.services.AuthService;
import uce.edu.web.auth.interfaces.TokenResponse;

@Path("/auth")
public class AuthResource {

    @Inject
    AuthService authService;

    @GET
    @Path("/token")
    @Produces(MediaType.APPLICATION_JSON)
    public TokenResponse token(@QueryParam("username") String username, @QueryParam("password") String password) {
        if (username == null || password == null) {
            throw new WebApplicationException("Username y password requeridos", 400);
        }

        Usuario authenticatedUser = authService.authenticate(username, password);
        if (authenticatedUser != null) {
            String issuer = "matricula-auth";
            long ttl = 3600;
            Instant now = Instant.now();
            Instant exp = now.plusSeconds(ttl);
            String jwt = Jwt.issuer(issuer)
                    .subject(username)
                    .groups(Set.of(authenticatedUser.rol))
                    .issuedAt(now)
                    .expiresAt(exp)
                    .sign();
            TokenResponse response = new TokenResponse(jwt, exp.getEpochSecond(), authenticatedUser.rol);
            return response;
        } else {
            throw new WebApplicationException("Credenciales inválidas", 401);
        }
    }
}
