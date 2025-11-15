package com.buildcomplete.examples.modularcqrsddd.orderprocessing.application.domain.events;

import com.buildcomplete.examples.modularcqrsddd.core.application.domainframework.DomainEvent;
import com.buildcomplete.examples.modularcqrsddd.core.application.domainsharedkernel.OrderId;
import java.util.List;
import java.util.UUID;

import com.buildcomplete.examples.modularcqrsddd.orderprocessing.application.domain.LineItem;
import com.buildcomplete.examples.modularcqrsddd.orderprocessing.application.domain.Order;
import lombok.Value;
import org.springframework.data.annotation.PersistenceCreator;

@Value
public class OrderSubmittedEvent extends DomainEvent {
    private final OrderId orderId;
    private final List<LineItem> lineItems;

    public OrderSubmittedEvent(Order order) {
        this.orderId = order.getId();
        this.lineItems = order.getLineItems();
    }

    @PersistenceCreator
    OrderSubmittedEvent(UUID id, OrderId orderId, List<LineItem> lineItems) {
        super(id);
        this.orderId = orderId;
        this.lineItems = lineItems;
    }
}
