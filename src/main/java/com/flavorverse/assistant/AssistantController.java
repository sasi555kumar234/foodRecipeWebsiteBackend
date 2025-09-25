package com.flavorverse.assistant;

import com.flavorverse.recipe.Recipe;
import com.flavorverse.recipe.RecipeRepository;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/assistant")
public class AssistantController {
  private final RecipeRepository repo;
  private final AssistantService service;

  public AssistantController(RecipeRepository repo, AssistantService service) {
    this.repo = repo;
    this.service = service;
  }

  @PostMapping("/ask")
  public Map<String, Object> ask(@RequestBody Map<String, String> body) {
    String query = Optional.ofNullable(body.get("query")).orElse("");
    List<Recipe> all = repo.findAll();
    List<String> words = Arrays.stream(query.toLowerCase().split("\\s+"))
        .filter(w -> !w.isBlank()).limit(5).toList();

    List<Recipe> candidates = all.stream()
        .filter(r -> {
          String t = Optional.ofNullable(r.getTitle()).orElse("").toLowerCase();
          return words.isEmpty() || words.stream().anyMatch(t::contains);
        })
        .limit(6)
        .collect(Collectors.toList());

    String answer = service.reply(query, candidates);

    List<Map<String, Object>> links = new ArrayList<>();
    if (!query.isBlank()) links.add(Map.of("label", "Search: " + query, "query", query));
    for (Recipe r : candidates) {
      links.add(Map.of("label", "View: " + r.getTitle(), "href", "/recipes/" + r.getId()));
    }
    return Map.of("answer", answer, "links", links);
  }
}
