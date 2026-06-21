package com.msvc_customers.app.repository;

import com.msvc_customers.app.collections.CustomerCollection;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import reactor.core.publisher.Mono;

public interface CustomerRepository extends ReactiveMongoRepository<CustomerCollection, String> {
    Mono<CustomerCollection> findByDocument(Integer document);
}
