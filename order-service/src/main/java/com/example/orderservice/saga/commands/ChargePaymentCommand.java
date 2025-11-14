package com.example.orderservice.saga.commands;

public record ChargePaymentCommand(String orderId, double amount) {}