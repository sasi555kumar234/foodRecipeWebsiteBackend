package com.flavorverse.user;

public class AuthDTOs {
  public static class SignupRequest {
    public String email;
    public String username;
    public String password;
  }
  public static class LoginRequest {
    public String identifier; // email or username
    public String password;
  }
  public static class AuthResponse {
    public boolean ok;
    public String message;
    public String username;
  }
}
