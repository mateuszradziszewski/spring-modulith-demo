package com.spyrosoft.springmodulithdemo.orderprocessing.ports.repository;

import java.util.Optional;
import java.util.UUID;

public interface OrderDtoRepositoryPort {
  Optional<OrderDto> findById(UUID id);

  void save(OrderDto order);
}
