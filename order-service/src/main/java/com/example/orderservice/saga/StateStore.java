package com.example.orderservice.saga;

import org.springframework.stereotype.Component;

import java.util.concurrent.ConcurrentHashMap;

@Component
public class StateStore {

    private final ConcurrentHashMap<String, String> states = new ConcurrentHashMap<>();

    public void update(String orderId, String state) {
        states.put(orderId, state);
    }

    public String get(String orderId) {
        return states.get(orderId);
    }
}
