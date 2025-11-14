package com.example.orderservice.saga.commands;

public record ReserveItemCommand(String orderId, String productId, int qty) {}
