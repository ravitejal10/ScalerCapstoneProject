package com.example.productservice.exceptions;

public class ProductLimitReachedException extends Exception {
    public ProductLimitReachedException(String message) {
        super(message);
    }
}
