package com.flavorverse.recipe;

import com.flavorverse.common.dto.PagedResponse;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class RecipeService {
  private final RecipeRepository repo;

  public RecipeService(RecipeRepository repo) { this.repo = repo; }

  public PagedResponse<RecipeDTO> search(String q, String tag, String sort, int page, int size, Integer maxTime) {
    Pageable pageable = switch (sort == null ? "popularity" : sort) {
      case "rating" -> PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "rating"));
      case "time"   -> PageRequest.of(page, size, Sort.by(Sort.Direction.ASC, "cookTimeMin"));
      default       -> PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "id"));
    };
    Page<Recipe> p;
    if (q != null && !q.isBlank()) {
      p = listToPage(repo.findByTitleContainingIgnoreCase(q), pageable);
    } else if (tag != null && !tag.isBlank()) {
      p = listToPage(repo.findByTagsContaining(tag), pageable);
    } else {
      p = repo.findAll(pageable);
    }
    Page<RecipeDTO> dto = p.map(RecipeDTO::from);
    return new PagedResponse<>(dto.getContent(), p.getTotalElements(), page, size);
  }

  public Recipe get(Long id) { return repo.findById(id).orElseThrow(); }

  private <T> Page<T> listToPage(List<T> list, Pageable pageable) {
    int start = (int) pageable.getOffset();
    int end   = Math.min(start + pageable.getPageSize(), list.size());
    List<T> content = start > end ? List.of() : list.subList(start, end);
    return new PageImpl<>(content, pageable, list.size());
  }

  @Transactional
  public Long create(String title,
                     String imageUrl,
                     int prepTimeMin,
                     int cookTimeMin,
                     int servings,
                     List<String> tags,
                     List<String> ingredientsLeft,
                     List<String> ingredientsRight,
                     List<String> steps) {

    if (title == null || title.isBlank()) {
      throw new IllegalArgumentException("Title required");
    }

    Recipe r = new Recipe();
    r.setTitle(title.trim());
    r.setImageUrl(imageUrl);
    r.setPrepTimeMin(prepTimeMin);
    r.setCookTimeMin(cookTimeMin);
    r.setServings(servings <= 0 ? 1 : servings);
    //r.setRating(0);
    Recipe saved = repo.save(r);
    Long id = saved.getId();

    if (ingredientsLeft != null) {
      for (String s : ingredientsLeft) {
        if (s != null && !s.isBlank()) repo.insertIngredientLeft(id, s.trim());
      }
    }
    if (ingredientsRight != null) {
      for (String s : ingredientsRight) {
        if (s != null && !s.isBlank()) repo.insertIngredientRight(id, s.trim());
      }
    }
    if (steps != null) {
      for (String s : steps) {
        if (s != null && !s.isBlank()) repo.insertStep(id, s.trim());
      }
    }
    if (tags != null) {
      for (String s : tags) {
        if (s != null && !s.isBlank()) repo.insertTag(id, s.trim());
      }
    }
    return id;
  }
}
