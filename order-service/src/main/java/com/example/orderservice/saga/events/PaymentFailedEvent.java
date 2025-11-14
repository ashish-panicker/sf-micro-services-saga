package com.example.orderservice.saga.events;

import com.fasterxml.jackson.annotation.JsonTypeName;

/**
 * {
 *     "-type": "OrderFailedEvent",
 */

@JsonTypeName("PaymentFailedEvent")
public record PaymentFailedEvent(String orderId, String reason) implements SagaEvent {
}
