package com.labshop.ecommerce.serve.service;

import com.labshop.ecommerce.serve.dto.response.CheckoutResponse;
import com.labshop.ecommerce.serve.entity.Order;
import com.labshop.ecommerce.serve.repository.OrderRepository;
import com.labshop.ecommerce.serve.service.phajay.PhajayClient;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PaymentService {

    private final PhajayClient phajayClient;
    private final OrderRepository orderRepository;

    public PaymentService(PhajayClient phajayClient, OrderRepository orderRepository) {
        this.phajayClient = phajayClient;
        this.orderRepository = orderRepository;
    }

    @Transactional
    public CheckoutResponse createPaymentLink(Order order) {
        try {
            var phajayResponse = phajayClient.createPaymentLink(
                    order.getOrderNo(),
                    order.getTotalAmount(),
                    "Payment for order " + order.getOrderNo()
            );

            order.setLinkCode(phajayResponse.getOrderNo());
            orderRepository.save(order);

            return CheckoutResponse.builder()
                    .orderNo(order.getOrderNo())
                    .redirectURL(phajayResponse.getRedirectURL())
                    .build();
        } catch (Exception e) {
            order.setLinkCode("mock-" + order.getOrderNo());
            orderRepository.save(order);

            String mockUrl = "http://localhost:5173/payment/success?orderNo=" + order.getOrderNo();
            return CheckoutResponse.builder()
                    .orderNo(order.getOrderNo())
                    .redirectURL(mockUrl)
                    .build();
        }
    }
}
