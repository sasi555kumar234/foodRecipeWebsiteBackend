package com.flavorverse.user;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import static com.flavorverse.user.AuthDTOs.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

  private final UserRepository users;

  public AuthController(UserRepository users) {
    this.users = users;
  }

  // Demo-only hashing. Replace with BCrypt for production.
  private String hash(String s) {
    try {
      var md = java.security.MessageDigest.getInstance("SHA-256");
      byte[] b = md.digest(s.getBytes(java.nio.charset.StandardCharsets.UTF_8));
      StringBuilder sb = new StringBuilder();
      for (byte x : b) sb.append(String.format("%02x", x));
      return sb.toString();
    } catch (Exception e) { throw new RuntimeException(e); }
  }

  @PostMapping("/signup")
  public ResponseEntity<?> signup(@RequestBody SignupRequest req) {
    if (req.email == null || req.username == null || req.password == null
        || req.email.isBlank() || req.username.isBlank() || req.password.isBlank()) {
      return ResponseEntity.badRequest().body(msg(false, "All fields are required", null));
    }
    if (users.findByEmail(req.email).isPresent()) {
      return ResponseEntity.badRequest().body(msg(false, "Email already in use", null));
    }
    if (users.findByUsername(req.username).isPresent()) {
      return ResponseEntity.badRequest().body(msg(false, "Username already in use", null));
    }
    String passwordHash = hash(req.password);
    User u = new User(req.email.trim(), req.username.trim(), passwordHash);
    users.save(u);
    return ResponseEntity.ok(msg(true, "Signup successful", u.getUsername()));
  }

  @PostMapping("/login")
  public ResponseEntity<?> login(@RequestBody LoginRequest req) {
    if (req.identifier == null || req.password == null
        || req.identifier.isBlank() || req.password.isBlank()) {
      return ResponseEntity.badRequest().body(msg(false, "Identifier and password required", null));
    }
    var u = users.findByEmail(req.identifier.trim())
                 .orElseGet(() -> users.findByUsername(req.identifier.trim()).orElse(null));
    if (u == null) {
      return ResponseEntity.status(401).body(msg(false, "User not found", null));
    }
    if (!hash(req.password).equals(u.getPasswordHash())) {
      return ResponseEntity.status(401).body(msg(false, "Invalid credentials", null));
    }
    return ResponseEntity.ok(msg(true, "Login successful", u.getUsername()));
  }

  private AuthResponse msg(boolean ok, String m, String username) {
    var r = new AuthResponse();
    r.ok = ok; r.message = m; r.username = username;
    return r;
  }
}
