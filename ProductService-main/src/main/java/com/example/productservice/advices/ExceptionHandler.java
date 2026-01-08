package com.example.productservice.advices;

import com.example.productservice.dtos.ExceptionDto;
import com.example.productservice.exceptions.ProductLimitReachedException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;

@ControllerAdvice
public class ExceptionHandler {
    @org.springframework.web.bind.annotation.ExceptionHandler(RuntimeException.class)
    public ResponseEntity<String> handleRuntimeException(RuntimeException e) {
        System.out.println("Something went wrong");
        return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @org.springframework.web.bind.annotation.ExceptionHandler(ProductLimitReachedException.class)
    public ResponseEntity<ExceptionDto> handleCustomException() {
        ExceptionDto exceptionDto = new ExceptionDto();
        exceptionDto.setMessage("Custom Exception");
        exceptionDto.setErrorCode("PRODUCT_LIMIT_REACHED");
        System.out.println("Something went wrong");
        return new ResponseEntity<>(exceptionDto, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
