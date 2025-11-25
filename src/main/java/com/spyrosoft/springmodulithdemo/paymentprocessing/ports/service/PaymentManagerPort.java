package com.spyrosoft.springmodulithdemo.paymentprocessing.ports.service;

import java.util.UUID;

public interface PaymentManagerPort {

  UUID startPayment(UUID orderId);

  void completePayment(UUID paymentId);
}
