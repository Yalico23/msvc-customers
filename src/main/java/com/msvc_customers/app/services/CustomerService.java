package com.msvc_customers.app.services;

import com.msvc_customer.app.model.CustomerBusinessCreateRequest;
import com.msvc_customer.app.model.CustomerCreateResponse;
import com.msvc_customer.app.model.CustomerFoundResponse;
import com.msvc_customer.app.model.CustomerPersonalCreateRequest;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

public interface CustomerService {
    Mono<CustomerCreateResponse> createBusiness(CustomerBusinessCreateRequest request);
    Mono<CustomerCreateResponse> createPersonal(CustomerPersonalCreateRequest request);
    Mono<CustomerFoundResponse> findClientById(String id);
}
