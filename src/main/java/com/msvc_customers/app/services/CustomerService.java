package com.msvc_customers.app.services;

import com.msvc_customer.app.model.*;
import reactor.core.publisher.Mono;

public interface CustomerService {
    Mono<CustomerCreateResponse> createBusiness(CustomerBusinessCreateRequest request);
    Mono<CustomerCreateResponse> createPersonal(CustomerPersonalCreateRequest request);
    Mono<CustomerFoundResponse> findClientById(String id);
}
