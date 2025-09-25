package com.flavorverse.config;

import com.flavorverse.recipe.Recipe;
import com.flavorverse.recipe.RecipeRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@Profile("!prod")
public class DevData {
  @Bean
  CommandLineRunner seed(RecipeRepository repo) {
    return args -> {
      if (repo.count() == 0) {
        Recipe r = new Recipe();
        r.setTitle("Classic Spaghetti Bolognese");
        r.setImageUrl("/assets/spaghetti.jpg");
        r.setRating(4.8);
        r.setCookTimeMin(45);
        r.setPrepTimeMin(15);
        r.setServings(4);
        r.setTags(List.of("Italian","Meat","Medium"));
        r.setIngredientsLeft(List.of("250g spaghetti","1 tbsp olive oil","1 onion, diced"));
        r.setIngredientsRight(List.of("400g ground beef","2 cups tomato sauce","Parmesan"));
        r.setSteps(List.of("Boil pasta","Brown beef with onion","Simmer sauce","Combine & serve"));
        repo.save(r);
      }
    };
  }
}
