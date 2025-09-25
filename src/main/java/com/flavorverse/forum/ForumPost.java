package com.flavorverse.forum;

import com.flavorverse.user.User;
import jakarta.persistence.*;
import java.time.Instant;
import java.util.List;

@Entity
public class ForumPost {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne(fetch = FetchType.LAZY)
  private ForumTopic topic;

  @ManyToOne(fetch = FetchType.LAZY)
  private User author;

  @Column(nullable = false)
  private String title;

  @Column(columnDefinition = "TEXT")
  private String content;

  private Instant createdAt;
  private Integer replies;

  @ElementCollection
  private List<String> tags;

  public ForumPost() {}

  public ForumPost(ForumTopic topic, User author, String title, String content,
                   Instant createdAt, Integer replies, List<String> tags) {
    this.topic = topic; this.author = author; this.title = title; this.content = content;
    this.createdAt = createdAt; this.replies = replies; this.tags = tags;
  }

  public Long getId() { return id; }
  public ForumTopic getTopic() { return topic; }
  public User getAuthor() { return author; }
  public String getTitle() { return title; }
  public String getContent() { return content; }
  public Instant getCreatedAt() { return createdAt; }
  public Integer getReplies() { return replies; }
  public List<String> getTags() { return tags; }

  public void setId(Long id) { this.id = id; }
  public void setTopic(ForumTopic topic) { this.topic = topic; }
  public void setAuthor(User author) { this.author = author; }
  public void setTitle(String title) { this.title = title; }
  public void setContent(String content) { this.content = content; }
  public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
  public void setReplies(Integer replies) { this.replies = replies; }
  public void setTags(List<String> tags) { this.tags = tags; }
}
