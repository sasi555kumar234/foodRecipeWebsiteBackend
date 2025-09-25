// src/main/java/com/flavorverse/forum/ForumPostRepository.java
package com.flavorverse.forum;

import org.springframework.data.jpa.repository.JpaRepository;
public interface ForumPostRepository extends JpaRepository<ForumPost, Long> {}
