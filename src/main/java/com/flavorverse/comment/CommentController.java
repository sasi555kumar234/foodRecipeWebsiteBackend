package com.flavorverse.comment;

import org.springframework.web.bind.annotation.*;
import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("/api/comments")
public class CommentController {
  private final CommentRepository repo;
  public CommentController(CommentRepository repo) { this.repo = repo; }

  @GetMapping("/recipe/{recipeId}")
  public List<Comment> forRecipe(@PathVariable Long recipeId) {
    return repo.findByRecipeIdOrderByCreatedAtDesc(recipeId);
  }

  @PostMapping
  public Comment create(@RequestBody Comment c) {
    c.setCreatedAt(Instant.now());
    return repo.save(c);
  }
}
