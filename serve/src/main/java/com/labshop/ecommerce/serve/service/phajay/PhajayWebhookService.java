package com.labshop.ecommerce.serve.service.phajay;

import com.labshop.ecommerce.serve.dto.response.PhajayWebhookPayload;
import com.labshop.ecommerce.serve.entity.*;
import com.labshop.ecommerce.serve.enums.OrderStatus;
import com.labshop.ecommerce.serve.repository.*;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
public class PhajayWebhookService {

    private final OrderRepository orderRepository;
    private final PaymentTransactionRepository transactionRepository;
    private final ObjectMapper objectMapper;

    public PhajayWebhookService(OrderRepository orderRepository, PaymentTransactionRepository transactionRepository, ObjectMapper objectMapper) {
        this.orderRepository = orderRepository;
        this.transactionRepository = transactionRepository;
        this.objectMapper = objectMapper;
    }

    @Transactional
    public void handleWebhook(PhajayWebhookPayload payload, String rawJson) {
        Order order = orderRepository.findByOrderNo(payload.getOrderNo())
                .orElseThrow(() -> new IllegalArgumentException("Order not found: " + payload.getOrderNo()));

        if (order.getStatus() == OrderStatus.PAID) {
            return;
        }

        if (!order.getTotalAmount().equals(payload.getTxnAmount())) {
            throw new IllegalArgumentException("Amount mismatch for order: " + payload.getOrderNo());
        }

        if ("PAYMENT_COMPLETED".equals(payload.getStatus())) {
            order.setStatus(OrderStatus.PAID);
            order.setPaidAt(LocalDateTime.now());
            orderRepository.save(order);
        }

        PaymentTransaction txn = PaymentTransaction.builder()
                .order(order)
                .orderNo(payload.getOrderNo())
                .linkCode(payload.getLinkCode())
                .transactionId(payload.getTransactionId())
                .paymentMethod(payload.getPaymentMethod())
                .txnAmount(payload.getTxnAmount())
                .status(payload.getStatus())
                .rawPayload(rawJson)
                .build();
        transactionRepository.save(txn);
    }
}
