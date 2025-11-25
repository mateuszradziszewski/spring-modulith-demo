package com.spyrosoft.springmodulithdemo.orderprocessing.application.domain.events;

import com.spyrosoft.springmodulithdemo.core.application.domainframework.DomainEvent;
import com.spyrosoft.springmodulithdemo.core.application.domainsharedkernel.OrderId;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.UUID;
import lombok.Value;
import org.springframework.data.annotation.PersistenceCreator;
import org.springframework.modulith.events.Externalized;

@Value
@Externalized("modular-monolith-topic.fifo::#{#this.getOrderId()}")
public class OrderPayedEvent extends DomainEvent {
    private final OrderId orderId;

    public OrderPayedEvent(OrderId orderId) {
        this.orderId = orderId;
    }

    @JsonCreator
    @PersistenceCreator
    OrderPayedEvent(@JsonProperty("id") UUID id,
                    @JsonProperty("orderId") OrderId orderId) {
        super(id);
        this.orderId = orderId;
    }
}
