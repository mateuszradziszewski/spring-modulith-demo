package com.spyrosoft.springmodulithdemo.orderprocessing.application;

import com.spyrosoft.springmodulithdemo.core.application.domainframework.DomainAggregateChange;
import com.spyrosoft.springmodulithdemo.core.application.domainsharedkernel.OrderId;
import com.spyrosoft.springmodulithdemo.orderprocessing.application.domain.Order;
import com.spyrosoft.springmodulithdemo.orderprocessing.ports.repository.OrderDto;
import com.spyrosoft.springmodulithdemo.orderprocessing.ports.repository.OrderDtoRepositoryPort;
import com.spyrosoft.springmodulithdemo.paymentprocessing.application.domain.events.PaymentCompletedEvent;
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
