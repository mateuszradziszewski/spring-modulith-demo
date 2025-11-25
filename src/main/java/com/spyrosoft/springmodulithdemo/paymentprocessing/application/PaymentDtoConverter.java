package com.spyrosoft.springmodulithdemo.paymentprocessing.application;

import com.spyrosoft.springmodulithdemo.core.application.domainsharedkernel.OrderId;
import com.spyrosoft.springmodulithdemo.core.application.domainsharedkernel.PaymentId;
import com.spyrosoft.springmodulithdemo.paymentprocessing.application.domain.Payment;
import com.spyrosoft.springmodulithdemo.paymentprocessing.ports.repository.PaymentDto;
import org.springframework.stereotype.Service;

@Service
class PaymentDtoConverter {

  PaymentDto convert(Payment payment) {
    return new PaymentDto(
        payment.getId().getValue(),
        payment.getOrderId().getValue(),
        payment.isComplete(),
        payment.getVersion());
  }

  public Payment convert(PaymentDto paymentDto) {
    return Payment.reconstitutingBuilder()
        .id(PaymentId.of(paymentDto.getId()))
        .orderId(OrderId.of(paymentDto.getOrderId()))
        .complete(paymentDto.isComplete())
        .version(paymentDto.getVersion())
        .build();
  }
}
