package com.buildcomplete.examples.modularcqrsddd.orderprocessing.application;

import com.buildcomplete.examples.modularcqrsddd.core.application.domainframework.DomainAggregateChange;
import com.buildcomplete.examples.modularcqrsddd.core.application.domainsharedkernel.OrderId;
import com.buildcomplete.examples.modularcqrsddd.orderprocessing.application.domain.Order;
import com.buildcomplete.examples.modularcqrsddd.orderprocessing.ports.repository.OrderDto;
import com.buildcomplete.examples.modularcqrsddd.orderprocessing.ports.repository.OrderDtoRepositoryPort;
import com.buildcomplete.examples.modularcqrsddd.paymentprocessing.application.domain.events.PaymentCompletedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.modulith.events.ApplicationModuleListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
class OrderManagementEventHandler {
    private final OrderDtoConverter orderDtoConverter;
    private final OrderDtoRepositoryPort orderRepository;
    private final ApplicationEventPublisher eventPublisher;

    @ApplicationModuleListener
    void handleEvent(PaymentCompletedEvent event) {
        Order order = getOrderById(event.getOrderId());
        DomainAggregateChange<Order> aggregateChange = order.completePayment();
        saveOrder(aggregateChange.getChangedAggregate());
        aggregateChange.getDomainEvents().forEach(eventPublisher::publishEvent);
    }

    private void saveOrder(Order order) {
        OrderDto changedOrderDto = orderDtoConverter.convert(order);
        orderRepository.save(changedOrderDto);
    }

    private Order getOrderById(OrderId orderId) {
        OrderDto orderDto = orderRepository.findById(orderId.getValue())
            .orElseThrow(() -> new IllegalStateException("Order should exist"));
        Order order = orderDtoConverter.convert(orderDto);
        return order;
    }
}
