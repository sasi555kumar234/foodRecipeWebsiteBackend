package com.flavorverse.recipe;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class Recipe {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false)
  private String title;

  private String imageUrl;
  private Double rating;
  private Integer cookTimeMin;
  private Integer prepTimeMin;
  private Integer servings;

  @ElementCollection
  private List<String> tags;

  @ElementCollection
  private List<String> ingredientsLeft;

  @ElementCollection
  private List<String> ingredientsRight;

  @ElementCollection
  private List<String> steps;

  public Recipe() {}

  public Recipe(String title, String imageUrl, Double rating, Integer cookTimeMin,
                Integer prepTimeMin, Integer servings, List<String> tags,
                List<String> ingredientsLeft, List<String> ingredientsRight, List<String> steps) {
    this.title = title;
    this.imageUrl = imageUrl;
    this.rating = rating;
    this.cookTimeMin = cookTimeMin;
    this.prepTimeMin = prepTimeMin;
    this.servings = servings;
    this.tags = tags;
    this.ingredientsLeft = ingredientsLeft;
    this.ingredientsRight = ingredientsRight;
    this.steps = steps;
  }

  public Long getId() { return id; }
  public String getTitle() { return title; }
  public String getImageUrl() { return imageUrl; }
  public Double getRating() { return rating; }
  public Integer getCookTimeMin() { return cookTimeMin; }
  public Integer getPrepTimeMin() { return prepTimeMin; }
  public Integer getServings() { return servings; }
  public List<String> getTags() { return tags; }
  public List<String> getIngredientsLeft() { return ingredientsLeft; }
  public List<String> getIngredientsRight() { return ingredientsRight; }
  public List<String> getSteps() { return steps; }

  public void setId(Long id) { this.id = id; }
  public void setTitle(String title) { this.title = title; }
  public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
  public void setRating(Double rating) { this.rating = rating; }
  public void setCookTimeMin(Integer cookTimeMin) { this.cookTimeMin = cookTimeMin; }
  public void setPrepTimeMin(Integer prepTimeMin) { this.prepTimeMin = prepTimeMin; }
  public void setServings(Integer servings) { this.servings = servings; }
  public void setTags(List<String> tags) { this.tags = tags; }
  public void setIngredientsLeft(List<String> ingredientsLeft) { this.ingredientsLeft = ingredientsLeft; }
  public void setIngredientsRight(List<String> ingredientsRight) { this.ingredientsRight = ingredientsRight; }
  public void setSteps(List<String> steps) { this.steps = steps; }
}
