package com.flavorverse.user;

import jakarta.persistence.*;

@Entity
@Table(name = "app_user", uniqueConstraints = {
  @UniqueConstraint(name = "uk_user_email", columnNames = "email"),
  @UniqueConstraint(name = "uk_user_username", columnNames = "username")
})
public class User {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false, unique = true)
  private String email;

  @Column(nullable = false, unique = true)
  private String username;

  @Column(nullable = false)
  private String passwordHash;

  public User() {}
  public User(String email, String username, String passwordHash) {
    this.email = email; this.username = username; this.passwordHash = passwordHash;
  }
  public Long getId() { return id; }
  public String getEmail() { return email; }
  public String getUsername() { return username; }
  public String getPasswordHash() { return passwordHash; }
  public void setId(Long id) { this.id = id; }
  public void setEmail(String email) { this.email = email; }
  public void setUsername(String username) { this.username = username; }
  public void setPasswordHash(String passwordHash) { this.passwordHash = passwordHash; }
}
