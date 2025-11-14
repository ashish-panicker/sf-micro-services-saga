package com.example.orderservice.saga.events;

import com.fasterxml.jackson.annotation.JsonTypeName;

@JsonTypeName("OrderCompletedEvent")
public record OrderCompletedEvent(String orderId) implements SagaEvent {}