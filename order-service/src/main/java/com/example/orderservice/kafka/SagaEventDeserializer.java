package com.example.orderservice.kafka;

import com.example.orderservice.saga.events.SagaEvent;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.common.serialization.Deserializer;

@Slf4j
public class SagaEventDeserializer implements Deserializer<SagaEvent> {

    private final ObjectMapper mapper = new ObjectMapper();

    @Override
    public SagaEvent deserialize(String topic, byte[] bytes) {
        try {
            return mapper.readValue(bytes, SagaEvent.class);
        } catch (Exception e) {
            log.error("Failed to deserialize: " + new String(bytes), e);
            throw new RuntimeException("Failed to deserialize: " + new String(bytes), e);
        }
    }
}