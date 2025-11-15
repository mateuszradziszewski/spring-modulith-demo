package com.buildcomplete.examples.modularcqrsddd.paymentprocessing.adapters.web;

import com.buildcomplete.examples.modularcqrsddd.paymentprocessing.ports.service.PaymentManagerPort;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/payment")
@RequiredArgsConstructor
class PaymentController {
  private final PaymentManagerPort paymentManagerPort;

  @PostMapping
  UUID startPayment(@RequestBody UUID orderId) {
    return paymentManagerPort.startPayment(orderId);
  }

  @PostMapping("/{paymentId}/complete")
  void completeBrokerPayment(@PathVariable UUID paymentId) {
    paymentManagerPort.completePayment(paymentId);
  }
}
