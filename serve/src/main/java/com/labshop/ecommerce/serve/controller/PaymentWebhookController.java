package com.labshop.ecommerce.serve.controller;

import com.labshop.ecommerce.serve.dto.response.PhajayWebhookPayload;
import com.labshop.ecommerce.serve.service.phajay.PhajayWebhookService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/payment")
public class PaymentWebhookController {

    private final PhajayWebhookService webhookService;
    private final ObjectMapper objectMapper;

    public PaymentWebhookController(PhajayWebhookService webhookService, ObjectMapper objectMapper) {
        this.webhookService = webhookService;
        this.objectMapper = objectMapper;
    }

    @PostMapping("/webhook")
    public ResponseEntity<Map<String, String>> handleWebhook(@RequestBody String rawBody) {
        try {
            PhajayWebhookPayload payload = objectMapper.readValue(rawBody, PhajayWebhookPayload.class);
            webhookService.handleWebhook(payload, rawBody);
            return ResponseEntity.ok(Map.of("status", "ok"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }
}
