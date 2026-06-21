package com.msvc_customers.app.services.impl;

import com.msvc_customer.app.model.CustomerBusinessCreateRequest;
import com.msvc_customer.app.model.CustomerCreateResponse;
import com.msvc_customer.app.model.CustomerFoundResponse;
import com.msvc_customer.app.model.CustomerPersonalCreateRequest;
import com.msvc_customers.app.collections.CustomerBusinessCollection;
import com.msvc_customers.app.collections.CustomerCollection;
import com.msvc_customers.app.enums.TypeCustomers;
import com.msvc_customers.app.exceptions.CustomerAlreadyExistsException;
import com.msvc_customers.app.exceptions.CustomerNotFoundException;
import com.msvc_customers.app.repository.CustomerBusinessRepository;
import com.msvc_customers.app.repository.CustomerRepository;
import com.msvc_customers.app.services.CustomerService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.time.LocalDate;
import java.util.UUID;

@Slf4j
@RequiredArgsConstructor
@Service
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;
    private final CustomerBusinessRepository businessRepository;


    @Override
    public Mono<CustomerCreateResponse> createBusiness(CustomerBusinessCreateRequest request) {
        log.info("Create Customer Business Request");
        return validateDocument(request.getDocument())
                .then(Mono.just(request))
                .flatMap(requestMono -> {
                    CustomerCollection customerCollection = new CustomerCollection();
                    customerCollection.setId(String.valueOf(UUID.randomUUID()));
                    customerCollection.setName(request.getName());
                    customerCollection.setType(TypeCustomers.BUSINESS);
                    customerCollection.setDocument(request.getDocument());
                    customerCollection.setCreateAt(LocalDate.now());
                    return customerRepository.save(customerCollection);
                })
                .flatMap(customerC -> {
                    CustomerBusinessCollection customerBusinessCollection = new CustomerBusinessCollection();
                    customerBusinessCollection.setId(String.valueOf(UUID.randomUUID()));
                    customerBusinessCollection.setCustomer_id(customerC.getId());
                    customerBusinessCollection.setRuc(request.getRuc());
                    customerBusinessCollection.setCompany_name(request.getCompanyName());
                    return businessRepository.save(customerBusinessCollection)
                            .map(customerBusinessCollection1 -> {
                                CustomerCreateResponse customerCreateResponse = new CustomerCreateResponse();
                                customerCreateResponse.setId(customerC.getId().toString());
                                return customerCreateResponse;
                            });
                });
    }

    @Override
    public Mono<CustomerCreateResponse> createPersonal(CustomerPersonalCreateRequest request) {
        return Mono.just(request)
                .flatMap(customerRequest -> {
                    CustomerCollection customerCollection = new CustomerCollection();
                    customerCollection.setId(String.valueOf(UUID.randomUUID()));
                    customerCollection.setName(request.getName());
                    customerCollection.setType(TypeCustomers.PERSONAL);
                    customerCollection.setDocument(request.getDocument());
                    customerCollection.setCreateAt(LocalDate.now());
                    return customerRepository.save(customerCollection);
                })
                .map(customerCollection -> {
                    CustomerCreateResponse customerCreateResponse = new CustomerCreateResponse();
                    customerCreateResponse.setId(customerCollection.getId().toString());
                    return customerCreateResponse;
                });
    }

    private Mono<Void> validateDocument(Integer document) {
        return customerRepository.findByDocument(document)
                .flatMap(customer ->
                        Mono.error(new CustomerAlreadyExistsException(
                                "Customer document already exists: " + document)))
                .then();
    }

    @Override
    public Mono<CustomerFoundResponse> findClientById(String id) {
        log.info("Finding customer by id {}", id);
        return this.customerRepository.findById(id)
                .switchIfEmpty(Mono.error(new CustomerNotFoundException("Customer not found with id: " + id)))
                .flatMap(customerCollection -> {
                    CustomerFoundResponse foundResponse = new CustomerFoundResponse();
                    foundResponse.setTypeCustomer(customerCollection.getType().toString());
                    return Mono.just(foundResponse);
                });
    }
}
