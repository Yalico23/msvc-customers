package com.msvc_customers.app.repository;

import com.msvc_customers.app.collections.CustomerBusinessCollection;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;

public interface CustomerBusinessRepository extends ReactiveMongoRepository<CustomerBusinessCollection, String> {
}
