// src/main/java/com/flavorverse/recipe/PageCollector.java
package com.flavorverse.recipe;

import org.springframework.data.domain.*;
import java.util.List;
import java.util.function.*;
import java.util.stream.Collector;

public class PageCollector {
  public static <T> Collector<T, ?, Page<T>> toPage(Pageable pageable) {
    return Collector.of(
      (Supplier<List<T>>) java.util.ArrayList::new,
      List::add,
      (left, right) -> { left.addAll(right); return left; },
      list -> {
        int start = (int) pageable.getOffset();
        int end = Math.min(start + pageable.getPageSize(), list.size());
        List<T> content = start > end ? List.of() : list.subList(start, end);
        return new PageImpl<>(content, pageable, list.size());
      }
    );
  }
}
