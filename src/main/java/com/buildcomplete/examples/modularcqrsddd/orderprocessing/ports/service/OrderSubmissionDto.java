package com.buildcomplete.examples.modularcqrsddd.orderprocessing.ports.service;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderSubmissionDto {
  private List<Entry> entries;

  @Data
  @NoArgsConstructor
  @AllArgsConstructor
  public static class Entry {
    UUID productId;
    int quantity;
  }
}
