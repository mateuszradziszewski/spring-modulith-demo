package com.buildcomplete.examples.modularcqrsddd.orderprocessing.ports.service;

import lombok.Data;

import java.util.List;
import java.util.UUID;

@Data
public class OrderSubmissionDto {
  private List<Entry> entries;

  @Data
  public static class Entry {
    UUID productId;
    int quantity;
  }
}
