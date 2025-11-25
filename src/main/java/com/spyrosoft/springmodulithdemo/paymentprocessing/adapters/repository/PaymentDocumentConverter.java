package com.spyrosoft.springmodulithdemo.paymentprocessing.adapters.repository;

import com.spyrosoft.springmodulithdemo.paymentprocessing.ports.repository.PaymentDto;
import org.springframework.stereotype.Component;

@Component
class PaymentDocumentConverter {

    PaymentDto convert(PaymentDocument document) {
        return new PaymentDto(
            document.getId(),
            document.getOrderId(),
            document.isComplete(),
            document.getVersion()
        );
    }

    PaymentDocument convert(PaymentDto paymentDto) {
        PaymentDocument document = new PaymentDocument();
        document.setId(paymentDto.getId());
        document.setVersion(paymentDto.getVersion());
        document.setOrderId(paymentDto.getOrderId());
        document.setComplete(paymentDto.isComplete());
        return document;
    }
}
