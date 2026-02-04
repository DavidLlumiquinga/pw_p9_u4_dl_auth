package uce.edu.web.auth.interfaces;

import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.Response;
import uce.edu.web.auth.services.AuthService;

@Path("/token")
public class AuthResource {

    @Inject
    private AuthService authService;

    @GET
    public Response login(@QueryParam("user") String user, 
                          @QueryParam("password") String password) {
        try {
            TokenResponse token = authService.authenticate(user, password);
            return Response.ok(token).build();
        } catch (Exception e) {
            return Response.status(Response.Status.UNAUTHORIZED)
                    .entity("Credenciales inválidas")
                    .build();
        }
    }
}
