package com.buildcomplete.examples.modularcqrsddd.paymentprocessing.ports.repository;

import lombok.Value;

import java.util.UUID;

@Value
public class PaymentDto {
  UUID id;
  UUID orderId;
  boolean complete;
  Long version;
}
