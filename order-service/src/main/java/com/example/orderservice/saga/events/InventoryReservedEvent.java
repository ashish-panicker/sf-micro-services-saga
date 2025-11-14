package com.example.orderservice.saga.events;

import com.fasterxml.jackson.annotation.JsonTypeName;

@JsonTypeName("InventoryReservedEvent")
public record InventoryReservedEvent(String orderId) implements SagaEvent {
}
