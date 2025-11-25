package com.spyrosoft.springmodulithdemo.core.application.domainframework;

import lombok.Builder;
import lombok.Value;

import java.util.List;

@Value
@Builder
public class DomainAggregateChange<DomainAggregateT extends DomainAggregateRoot> {
    private DomainAggregateT changedAggregate;
    private List<DomainEvent> domainEvents;
}
