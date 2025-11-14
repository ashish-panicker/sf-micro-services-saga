package com.example.orderservice.saga.commands;


public record RefundPaymentCommand(String orderId, double amount) {}