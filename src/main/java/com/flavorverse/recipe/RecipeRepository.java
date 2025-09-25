package com.flavorverse.recipe;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface RecipeRepository extends JpaRepository<Recipe, Long> {

  // Search helpers
  List<Recipe> findByTitleContainingIgnoreCase(String q);
  List<Recipe> findByTagsContaining(String tag);

  // Child inserts (adjust columns if your DB uses different names)
  @Modifying @Transactional
  @Query(value = "insert into recipe_ingredients_left(recipe_id, ingredients_left) values(:id, :val)", nativeQuery = true)
  void insertIngredientLeft(@Param("id") Long id, @Param("val") String val);

  @Modifying @Transactional
  @Query(value = "insert into recipe_ingredients_right(recipe_id, ingredients_right) values(:id, :val)", nativeQuery = true)
  void insertIngredientRight(@Param("id") Long id, @Param("val") String val);

  @Modifying @Transactional
  @Query(value = "insert into recipe_steps(recipe_id, steps) values(:id, :val)", nativeQuery = true)
  void insertStep(@Param("id") Long id, @Param("val") String val);

  @Modifying @Transactional
  @Query(value = "insert into recipe_tags(recipe_id, tags) values(:id, :val)", nativeQuery = true)
  void insertTag(@Param("id") Long id, @Param("val") String val);
}
