package com.flavorverse.recipe.dto;

import java.util.List;

public class RecipeCreateRequest {
  public String title;
  public String imageUrl;
  public Integer prepTimeMin;
  public Integer cookTimeMin;
  public Integer servings;
  public List<String> tags;
  public List<String> ingredientsLeft;
  public List<String> ingredientsRight;
  public List<String> steps;
}