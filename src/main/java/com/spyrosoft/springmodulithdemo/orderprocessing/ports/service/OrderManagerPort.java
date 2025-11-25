package com.spyrosoft.springmodulithdemo.orderprocessing.ports.service;

import java.util.UUID;

public interface OrderManagerPort {

  UUID submitOrder(OrderSubmissionDto orderSubmission);
}
