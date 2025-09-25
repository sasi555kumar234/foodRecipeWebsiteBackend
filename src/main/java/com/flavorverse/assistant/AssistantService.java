package com.flavorverse.assistant;

import com.flavorverse.recipe.Recipe;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AssistantService {
  private final LlmClient llm;

  public AssistantService(LlmClient llm) {
    this.llm = llm;
  }

  public String reply(String query, List<Recipe> context) {
    // Build concise context from your recipes (titles + short fields)
    String ctx = context.stream()
        .map(r -> "- " + r.getTitle() + timeServings(r))
        .collect(Collectors.joining("\n"));

    String system = "You are FlavorVerse's helpful culinary assistant. "
        + "Answer clearly and concisely, with practical cooking guidance. "
        + "Prefer simple steps, ingredient swaps, nutrition tips, and time estimates. "
        + "If asked for a recipe, give a short method (5-7 steps), then suggest 2-3 variations. "
        + "If safety is relevant, mention it briefly (food safety temps, allergens).";

    String user = "User query: " + query + "\n"
        + "Relevant recipes from our site:\n"
        + (ctx.isBlank() ? "(none found)" : ctx) + "\n"
        + "Please give a self-contained answer that works even if links are not clicked.";

    try {
      String ans = llm.chat(system, user);
      if (ans == null || ans.isBlank()) return fallback(query, context);
      return ans.trim();
    } catch (Exception e) {
      return fallback(query, context);
    }
  }

  private String timeServings(Recipe r) {
    String t = "";
    if (r.getCookTimeMin() != null) t += " | time: " + r.getCookTimeMin() + " min";
    if (r.getServings() != null) t += " | servings: " + r.getServings();
    return t;
  }

  private String fallback(String query, List<Recipe> context) {
    if (query == null || query.isBlank()) {
      return "Ask me anything—ingredients on hand, cuisine, time limit, dietary needs—and I’ll suggest recipes.";
    }
    if (context == null || context.isEmpty()) {
      return "Here’s a quick approach: describe key ingredients and your time limit (e.g., “paneer + spinach, 20 min”). "
          + "I’ll recommend fast options and substitutions.";
    }
    String names = context.stream().map(Recipe::getTitle).limit(3).collect(Collectors.joining(", "));
    return "Based on your query, consider: " + names + ". Ask for a quick method or ingredient swaps if needed.";
  }
}
