package com.example.orderservice.controller;

import com.example.orderservice.saga.OrchestratorService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrchestratorService orchestrator;

    @PostMapping
    public String placeOrder(@RequestParam String productId,
                             @RequestParam int qty,
                             @RequestParam double amount) {

        return orchestrator.startSaga(productId, qty, amount);
    }
}