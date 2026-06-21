package com.msvc_customers.app.controller;

import com.msvc_customer.app.api.ApiApi;
import com.msvc_customer.app.model.CustomerBusinessCreateRequest;
import com.msvc_customer.app.model.CustomerCreateResponse;
import com.msvc_customer.app.model.CustomerFoundResponse;
import com.msvc_customer.app.model.CustomerPersonalCreateRequest;
import com.msvc_customers.app.services.CustomerService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/customer")
public class UserController implements ApiApi {

    private final CustomerService customerService;

    @PostMapping("/business")
    @Override
    public Mono<ResponseEntity<CustomerCreateResponse>> _createCustomerBusiness(Mono<CustomerBusinessCreateRequest> customerBusinessCreateRequest, ServerWebExchange exchange) {
        log.info("create customer business");
        return customerBusinessCreateRequest
                .flatMap(customerService::createBusiness)
                .map(ResponseEntity::ok);
    }

    @PostMapping("/personal")
    @Override
    public Mono<ResponseEntity<CustomerCreateResponse>> _createCustomerPersonal(Mono<CustomerPersonalCreateRequest> customerPersonalCreateRequest, ServerWebExchange exchange) {
        log.info("create customer personal");
        return customerPersonalCreateRequest
                .flatMap(customerService::createPersonal)
                .map(ResponseEntity::ok);
    }

    @GetMapping("/{id}")
    @Override
    public Mono<ResponseEntity<CustomerFoundResponse>> _findClientById(@PathVariable String id, ServerWebExchange exchange) {
        log.info("find client by id {}", id);
        return this.customerService.findClientById(id)
                .map(ResponseEntity::ok);
    }

}
