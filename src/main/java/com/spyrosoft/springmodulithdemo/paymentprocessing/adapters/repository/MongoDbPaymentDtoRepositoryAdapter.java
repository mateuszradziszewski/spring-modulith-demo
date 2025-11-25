package com.spyrosoft.springmodulithdemo.paymentprocessing.adapters.repository;

import com.spyrosoft.springmodulithdemo.paymentprocessing.ports.repository.PaymentDto;
import com.spyrosoft.springmodulithdemo.paymentprocessing.ports.repository.PaymentDtoRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
@RequiredArgsConstructor
class MongoDbPaymentDtoRepositoryAdapter implements PaymentDtoRepositoryPort {
    private final PaymentMongoRepository paymentMongoRepository;
    private final PaymentDocumentConverter converter;
    @Override
    public Optional<PaymentDto> findById(UUID id) {
        return paymentMongoRepository.findById(id).map(converter::convert);
    }

    @Override
    public void save(PaymentDto paymentDto) {
        PaymentDocument document = converter.convert(paymentDto);
        paymentMongoRepository.save(document);
    }
}
