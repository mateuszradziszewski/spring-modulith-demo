package com.spyrosoft.springmodulithdemo.orderprocessing.adapters.web;

import com.spyrosoft.springmodulithdemo.orderprocessing.ports.service.OrderManagerPort;
import com.spyrosoft.springmodulithdemo.orderprocessing.ports.service.OrderSubmissionDto;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/order")
@RequiredArgsConstructor
class OrderController {
    private final OrderManagerPort orderManagerPort;

    @PostMapping
    UUID submitOrder(@RequestBody OrderSubmissionDto orderSubmission) {
        return orderManagerPort.submitOrder(orderSubmission);
    }
}
