package com.flavorverse.comment;

import com.flavorverse.recipe.Recipe;
import com.flavorverse.user.User;
import jakarta.persistence.*;
import java.time.Instant;

@Entity
public class Comment {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  private Recipe recipe;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  private User author;

  @Column(columnDefinition = "TEXT", nullable = false)
  private String content;

  @Column(nullable = false)
  private Instant createdAt;

  public Comment() {}

  public Comment(Recipe recipe, User author, String content, Instant createdAt) {
    this.recipe = recipe;
    this.author = author;
    this.content = content;
    this.createdAt = createdAt;
  }

  public Long getId() { return id; }
  public Recipe getRecipe() { return recipe; }
  public User getAuthor() { return author; }
  public String getContent() { return content; }
  public Instant getCreatedAt() { return createdAt; }

  public void setId(Long id) { this.id = id; }
  public void setRecipe(Recipe recipe) { this.recipe = recipe; }
  public void setAuthor(User author) { this.author = author; }
  public void setContent(String content) { this.content = content; }
  public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
}
