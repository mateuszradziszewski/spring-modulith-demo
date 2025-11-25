package com.spyrosoft.springmodulithdemo.paymentprocessing.ports.repository;

import java.util.Optional;
import java.util.UUID;

public interface PaymentDtoRepositoryPort {
    Optional<PaymentDto> findById(UUID id);
    void save(PaymentDto paymentDto);
}
