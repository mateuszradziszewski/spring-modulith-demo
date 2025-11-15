package com.buildcomplete.examples.modularcqrsddd.paymentprocessing.adapters.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.UUID;

interface PaymentMongoRepository extends MongoRepository<PaymentDocument, UUID> {
}
