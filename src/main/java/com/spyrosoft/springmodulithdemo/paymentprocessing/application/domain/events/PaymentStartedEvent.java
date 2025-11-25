package com.spyrosoft.springmodulithdemo.paymentprocessing.application.domain.events;

import com.spyrosoft.springmodulithdemo.core.application.domainframework.DomainEvent;
import java.util.UUID;

import com.spyrosoft.springmodulithdemo.paymentprocessing.application.domain.Payment;
import com.spyrosoft.springmodulithdemo.core.application.domainsharedkernel.PaymentId;
import lombok.Value;
import org.springframework.data.annotation.PersistenceCreator;

@Value
public class PaymentStartedEvent extends DomainEvent {
    private final PaymentId paymentId;

    public PaymentStartedEvent(Payment payment) {
        this.paymentId = payment.getId();
    }

    @PersistenceCreator
    PaymentStartedEvent(UUID id, PaymentId paymentId) {
        super(id);
        this.paymentId = paymentId;
    }
}
