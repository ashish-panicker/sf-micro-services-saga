package com.example.orderservice.saga.events;

import com.fasterxml.jackson.annotation.JsonTypeName;

@JsonTypeName("PaymentChargedEvent")
public record PaymentChargedEvent(String orderId) implements SagaEvent {}