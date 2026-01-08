package com.example.paymentservice.dtos;


public class InitiatePaymentDto {
    private String email;
    private String phoneNumber;
    private Long amount;
    private String orderId;

    public String getOrderId() {
        return this.orderId;
    }

    public Long getAmount() {
        return this.amount;
    }

    public String getEmail() {
        return this.email;
    }

    public String getPhoneNumber() {
        return this.phoneNumber;
    }
}
