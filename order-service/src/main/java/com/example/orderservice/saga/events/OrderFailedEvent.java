package com.example.orderservice.saga.events;

import com.fasterxml.jackson.annotation.JsonTypeName;

@JsonTypeName("OrderFailedEvent")
public record OrderFailedEvent(String orderId, String reason) implements SagaEvent {}