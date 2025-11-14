package com.example.orderservice.saga.events;

import com.fasterxml.jackson.annotation.JsonTypeInfo;

/**
 * Use Jackson Polymorphic JSON with a stable “type” in payload
 * NEVER rely on Java default serialization.
 * Use JSON + a schema registry-compatible structure.
 * Store the class type in a header.
 * Spring Kafka JSON Serializer + type header
 * and
 * Polymorphic deserialization with Jackson @JsonTypeInfo
 * This ensures:
 * A service can deserialize messages even if packages differ.
 * Versioning is supported.
 * You never leak Java classpaths into Kafka messages.
 */
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.PROPERTY,
        property = "_type"
)
public interface SagaEvent {
}


