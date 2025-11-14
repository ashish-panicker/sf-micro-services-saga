package com.example.orderservice.saga.commands;

public record ReleaseItemCommand(String orderId, String productId, int qty) {}
