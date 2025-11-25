package com.spyrosoft.springmodulithdemo.orderprocessing.adapters.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.UUID;

interface OrderDocumentMongoRepository extends MongoRepository<OrderDocument, UUID> {
}
