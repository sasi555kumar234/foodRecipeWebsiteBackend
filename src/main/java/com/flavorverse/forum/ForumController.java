package com.flavorverse.forum;

import org.springframework.web.bind.annotation.*;
import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("/api/forum")
public class ForumController {
  private final ForumTopicRepository topics;
  private final ForumPostRepository posts;

  public ForumController(ForumTopicRepository topics, ForumPostRepository posts) {
    this.topics = topics; this.posts = posts;
  }

  @GetMapping("/topics") public List<ForumTopic> allTopics() { return topics.findAll(); }
  @GetMapping("/posts") public List<ForumPost> posts() { return posts.findAll(); }

  @PostMapping("/posts")
  public ForumPost create(@RequestBody ForumPost p) {
    p.setCreatedAt(Instant.now());
    p.setReplies(0);
    return posts.save(p);
  }
}
