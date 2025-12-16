package com.konsentrat.konsentrat.dto;

public class LoginResponse {
    private String accessToken;
    private String tokenType;
    private long expiresInSeconds;
    private String role;
    private String username;

    public LoginResponse(String accessToken, long expiresInSeconds, String role, String username) {
        this.accessToken = accessToken;
        this.tokenType = "Bearer";
        this.expiresInSeconds = expiresInSeconds;
        this.role = role;
        this.username = username;
    }

    public String getAccessToken() { return accessToken; }
    public String getTokenType() { return tokenType; }
    public long getExpiresInSeconds() { return expiresInSeconds; }
    public String getRole() { return role; }
    public String getUsername() { return username; }
}
