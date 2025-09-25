package com.flavorverse.assistant;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.time.Duration;

@Component
public class LlmClient {

  private static final MediaType JSON
      = MediaType.parse("application/json; charset=utf-8");

  private final OkHttpClient client;
  private final ObjectMapper mapper = new ObjectMapper();
  private final String apiKey;
  private final String model;

  public LlmClient(
      @Value("${assistant.openai.apiKey}") String apiKey,
      @Value("${assistant.model:gpt-4o-mini}") String model,
      @Value("${assistant.timeoutMs:120000}") long timeoutMs
  ) {
    this.apiKey = apiKey;
    this.model = model;
    this.client = new OkHttpClient.Builder()
        .callTimeout(Duration.ofMillis(timeoutMs))
        .build();
  }

  public String chat(String systemPrompt, String userPrompt) throws Exception {
    String payload =
        "{"
            + "\"model\":" + quote(model) + ","
            + "\"messages\":["
              + "{\"role\":\"system\",\"content\":" + quote(systemPrompt) + "},"
              + "{\"role\":\"user\",\"content\":" + quote(userPrompt) + "}"
            + "],"
            + "\"temperature\":0.4,"
            + "\"max_tokens\":500"
        + "}";

    Request request = new Request.Builder()
    		.url("https://api.openai.com/v1/chat/completions")
    		.header("Authorization", "Bearer " + apiKey)
    		.header("Content-Type", "application/json")
    		.post(RequestBody.create(payload, MediaType.parse("application/json; charset=utf-8")))
    		.build();

    try (Response response = client.newCall(request).execute()) {
      if (!response.isSuccessful()) {
        String errBody = response.body() != null ? response.body().string() : "";
        throw new IOException("LLM HTTP " + response.code() + ": " + errBody);
      }
      String body = response.body() != null ? response.body().string() : "";
      JsonNode root = mapper.readTree(body);
      JsonNode msg = root.at("/choices/0/message/content");
      return msg.isMissingNode() ? "" : msg.asText();
    }
  }

  private static String quote(String s) {
    if (s == null) s = "";
    String escaped = s
        .replace("\\", "\\\\")
        .replace("\"", "\\\"")
        .replace("\r", "\\r")
        .replace("\n", "\\n");
    return "\"" + escaped + "\"";
  }
}
