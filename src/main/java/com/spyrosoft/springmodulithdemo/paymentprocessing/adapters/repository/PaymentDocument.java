package com.spyrosoft.springmodulithdemo.paymentprocessing.adapters.repository;

import lombok.Data;

import java.util.UUID;

@Data
class PaymentDocument {
    private UUID id;
    private UUID orderId;
    private boolean complete;
    private Long version;
}
