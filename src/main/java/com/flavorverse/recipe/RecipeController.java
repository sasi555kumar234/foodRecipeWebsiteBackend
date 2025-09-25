package com.flavorverse.recipe;

import com.flavorverse.common.dto.PagedResponse;
import com.flavorverse.recipe.dto.RecipeCreateRequest;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.constraints.Min;
import java.util.Map;

@RestController
@RequestMapping("/api/recipes")
public class RecipeController {

  private final RecipeService service;

  public RecipeController(RecipeService service) {
    this.service = service;
  }

  @PostMapping
  public Map<String,Object> create(@RequestBody RecipeCreateRequest req) {
    Long id = service.create(
        req.title,
        req.imageUrl,
        req.prepTimeMin == null ? 0 : req.prepTimeMin,
        req.cookTimeMin == null ? 0 : req.cookTimeMin,
        req.servings == null ? 1 : req.servings,
        req.tags, req.ingredientsLeft, req.ingredientsRight, req.steps
    );
    return java.util.Map.of("id", id); // critical: must include "id"
  }
  @GetMapping
  public PagedResponse<RecipeDTO> list(
      @RequestParam(required = false) String q,
      @RequestParam(required = false) String tag,
      @RequestParam(required = false, defaultValue = "popularity") String sort,
      @RequestParam(defaultValue = "0") @Min(0) int page,
      @RequestParam(defaultValue = "12") @Min(1) int size,
      @RequestParam(required = false) Integer maxTime
  ) {
    return service.search(q, tag, sort, page, size, maxTime);
  }

  @GetMapping("/{id}")
  public Recipe get(@PathVariable Long id) {
    return service.get(id);
  }
}
