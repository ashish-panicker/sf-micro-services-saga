package com.example.orderservice.saga.events;

import com.fasterxml.jackson.annotation.JsonTypeName;

@JsonTypeName("InventoryReservationFailedEvent")
public record InventoryReservationFailedEvent(String orderId, String reason)
        implements SagaEvent {
}