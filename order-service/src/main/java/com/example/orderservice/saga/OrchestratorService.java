package com.example.orderservice.saga;

import com.example.orderservice.saga.commands.*;
import com.example.orderservice.saga.events.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrchestratorService {

    private final KafkaTemplate<String, Object> kafka;
    private final StateStore store;

    @Value("${topics.inventoryCommands}")
    private String inventoryCommands;

    @Value("${topics.paymentCommands}")
    private String paymentCommands;

    @Value("${topics.orderEvents}")
    private String orderEvents;

    public String startSaga(String productId, int qty, double amount) {
        String orderId = java.util.UUID.randomUUID().toString();

        store.update(orderId, "STARTED");

        log.info("Starting saga for order {}", orderId);

        kafka.send(inventoryCommands, new ReserveItemCommand(orderId, productId, qty));

        return orderId;
    }

    @KafkaListener(topics = "${topics.inventoryEvents}", containerFactory = "sagaEventFactory")
    public void onInventoryEvent(SagaEvent event) {
        log.info("Inventory event received: {}", event);

        switch (event) {
            case InventoryReservedEvent e -> {
                store.update(e.orderId(), "INVENTORY_RESERVED");
                kafka.send(paymentCommands, new ChargePaymentCommand(e.orderId(), 100));
            }
            case InventoryReservationFailedEvent e -> {
                store.update(e.orderId(), "FAILED");
                kafka.send(orderEvents, new OrderFailedEvent(e.orderId(), e.reason()));
            }
            default -> log.warn("Unknown event {}", event);
        }
    }

    @KafkaListener(topics = "${topics.paymentEvents}", containerFactory = "sagaEventFactory")
    public void onPaymentEvent(SagaEvent event) {
        log.info("Payment event received: {}", event);

        switch (event) {
            case PaymentChargedEvent e -> {
                store.update(e.orderId(), "COMPLETED");
                kafka.send(orderEvents, new OrderCompletedEvent(e.orderId()));
            }
            case PaymentFailedEvent e -> {
                store.update(e.orderId(), "PAYMENT_FAILED");
                kafka.send(orderEvents, new OrderFailedEvent(e.orderId(), e.reason()));
            }
            default -> log.warn("Unknown event {}", event);
        }
    }
}