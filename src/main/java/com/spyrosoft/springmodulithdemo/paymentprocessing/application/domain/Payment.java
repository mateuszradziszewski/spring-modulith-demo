package com.spyrosoft.springmodulithdemo.paymentprocessing.application.domain;

import com.spyrosoft.springmodulithdemo.core.application.domainframework.DomainAggregateChange;
import com.spyrosoft.springmodulithdemo.core.application.domainframework.DomainAggregateRoot;
import com.spyrosoft.springmodulithdemo.core.application.domainsharedkernel.OrderId;
import com.spyrosoft.springmodulithdemo.core.application.domainsharedkernel.PaymentId;
import com.spyrosoft.springmodulithdemo.paymentprocessing.application.domain.events.PaymentCompletedEvent;
import lombok.Builder;
import lombok.Value;

import java.util.List;

@Value
public class Payment extends DomainAggregateRoot<PaymentId> {
    private final OrderId orderId;
    private final String brokerPaymentId;
    private final boolean complete;

    @Builder(builderMethodName = "reconstitutingBuilder", builderClassName = "ReconstitutingBuilder", toBuilder = true)
    public Payment(PaymentId id, Long version, OrderId orderId, String brokerPaymentId, boolean complete) {
        super(id, version);
        this.orderId = orderId;
        this.brokerPaymentId = brokerPaymentId;
        this.complete = complete;
    }

    @Builder(builderMethodName = "constitutingBuilder", builderClassName = "ConstitutingBuilder")
    public Payment(OrderId orderId, String brokerPaymentId, boolean complete) {
        super(PaymentId.randomPaymentId(), null);
        this.orderId = orderId;
        this.brokerPaymentId = brokerPaymentId;
        this.complete = complete;
    }

    public DomainAggregateChange<Payment> complete() {
        Payment changedPayment = this.toBuilder()
                .complete(true)
                .build();
        PaymentCompletedEvent paymentCompletedEvent = new PaymentCompletedEvent(changedPayment.getId(), changedPayment.getOrderId());
        return DomainAggregateChange.<Payment>builder()
                .changedAggregate(changedPayment)
                .domainEvents(List.of(paymentCompletedEvent))
                .build();
    }
}
