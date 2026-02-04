package uce.edu.web.auth.interfaces;



public class TokenResponse {
    public String accessToken;
    public long expiresAt;
    public String role;

    public TokenResponse() {}
    
    public TokenResponse(String accessToken, long expiresAt, String role) {
        this.accessToken = accessToken;
        this.expiresAt = expiresAt;
        this.role = role;
    }
}