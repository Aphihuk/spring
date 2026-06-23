package com.labshop.ecommerce.serve.service;

import com.labshop.ecommerce.serve.dto.request.CreateOrderRequest;
import com.labshop.ecommerce.serve.dto.response.CheckoutResponse;
import com.labshop.ecommerce.serve.dto.response.OrderResponse;
import com.labshop.ecommerce.serve.entity.*;
import com.labshop.ecommerce.serve.enums.OrderStatus;
import com.labshop.ecommerce.serve.exception.ResourceNotFoundException;
import com.labshop.ecommerce.serve.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final ProductRepository productRepository;
    private final PaymentService paymentService;

    public OrderService(OrderRepository orderRepository, OrderItemRepository orderItemRepository, ProductRepository productRepository, PaymentService paymentService) {
        this.orderRepository = orderRepository;
        this.orderItemRepository = orderItemRepository;
        this.productRepository = productRepository;
        this.paymentService = paymentService;
    }

    @Transactional
    public CheckoutResponse createOrder(CreateOrderRequest request, User customer) {
        String orderNo = "ORD-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        BigDecimal totalAmount = BigDecimal.ZERO;

        Order order = Order.builder()
                .orderNo(orderNo)
                .customer(customer)
                .totalAmount(BigDecimal.ZERO)
                .status(OrderStatus.PENDING)
                .build();
        order = orderRepository.save(order);

        for (var itemReq : request.getItems()) {
            Product product = productRepository.findById(itemReq.getProductId())
                    .orElseThrow(() -> new ResourceNotFoundException("Product not found: " + itemReq.getProductId()));
            BigDecimal subtotal = product.getPrice().multiply(BigDecimal.valueOf(itemReq.getQuantity()));
            totalAmount = totalAmount.add(subtotal);

            OrderItem item = OrderItem.builder()
                    .order(order)
                    .product(product)
                    .productName(product.getName())
                    .unitPrice(product.getPrice())
                    .quantity(itemReq.getQuantity())
                    .build();
            orderItemRepository.save(item);
        }

        order.setTotalAmount(totalAmount);
        order = orderRepository.save(order);

        return paymentService.createPaymentLink(order);
    }

    public OrderResponse getByOrderNo(String orderNo) {
        Order order = orderRepository.findByOrderNo(orderNo)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found"));
        return toResponse(order);
    }

    public List<OrderResponse> getMyOrders(User customer) {
        return orderRepository.findByCustomerOrderByCreatedAtDesc(customer)
                .stream().map(this::toResponse).toList();
    }

    public List<OrderResponse> getAllOrders() {
        return orderRepository.findAllByOrderByCreatedAtDesc()
                .stream().map(this::toResponse).toList();
    }

    private OrderResponse toResponse(Order o) {
        return OrderResponse.builder()
                .id(o.getId()).orderNo(o.getOrderNo())
                .customerId(o.getCustomer().getId())
                .totalAmount(o.getTotalAmount())
                .status(o.getStatus().name())
                .linkCode(o.getLinkCode())
                .createdAt(o.getCreatedAt()).paidAt(o.getPaidAt())
                .items(o.getItems().stream().map(i -> OrderResponse.OrderItemResponse.builder()
                        .id(i.getId()).productId(i.getProduct().getId())
                        .productName(i.getProductName()).unitPrice(i.getUnitPrice())
                        .quantity(i.getQuantity()).build()).toList())
                .build();
    }
}
