package com.flavorverse.recipe;

import java.util.List;

public record RecipeDTO(Long id, String title, String imageUrl, Double rating,
                        Integer cookTimeMin, Integer prepTimeMin, Integer servings,
                        List<String> tags) {
  public static RecipeDTO from(Recipe r) {
    return new RecipeDTO(
      r.getId(), r.getTitle(), r.getImageUrl(), r.getRating(),
      r.getCookTimeMin(), r.getPrepTimeMin(), r.getServings(), r.getTags()
    );
  }
}
