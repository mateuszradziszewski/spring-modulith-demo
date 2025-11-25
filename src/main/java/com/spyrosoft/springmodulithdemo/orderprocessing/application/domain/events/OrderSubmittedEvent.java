package com.spyrosoft.springmodulithdemo.orderprocessing.application.domain.events;

import com.spyrosoft.springmodulithdemo.core.application.domainframework.DomainEvent;
import com.spyrosoft.springmodulithdemo.core.application.domainsharedkernel.OrderId;
import java.util.List;
import java.util.UUID;

import com.spyrosoft.springmodulithdemo.orderprocessing.application.domain.LineItem;
import com.spyrosoft.springmodulithdemo.orderprocessing.application.domain.Order;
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
