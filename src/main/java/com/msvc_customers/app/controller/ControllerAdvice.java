package com.msvc_customers.app.controller;

import com.msvc_customer.app.model.ErrorResponse;
import com.msvc_customers.app.exceptions.CustomerAlreadyExistsException;
import com.msvc_customers.app.exceptions.CustomerNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.List;

@RestControllerAdvice
public class ControllerAdvice {

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(CustomerAlreadyExistsException.class)
    public ErrorResponse handleIsDisabledException(CustomerAlreadyExistsException e) {
        ErrorResponse errorResponse = new ErrorResponse();
        errorResponse.setCode("400");
        errorResponse.setMessage(List.of(e.getMessage()));
        errorResponse.setDatetime(String.valueOf(LocalDateTime.now()));
        return errorResponse;
    }

    @ResponseStatus(HttpStatus.NOT_FOUND)
    @ExceptionHandler(CustomerNotFoundException.class)
    public ErrorResponse handleNotFoundException(CustomerNotFoundException e) {
        ErrorResponse errorResponse = new ErrorResponse();
        errorResponse.setCode("404");
        errorResponse.setMessage(List.of(e.getMessage()));
        errorResponse.setDatetime(String.valueOf(LocalDateTime.now()));
        return errorResponse;
    }

    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    @ExceptionHandler(Exception.class)
    public ErrorResponse handlegeneralException(Exception e) {
        ErrorResponse errorResponse = new ErrorResponse();
        errorResponse.setCode("500");
        errorResponse.setMessage(List.of(e.getMessage()));
        errorResponse.setDatetime(String.valueOf(LocalDateTime.now()));
        return errorResponse;
    }
}
