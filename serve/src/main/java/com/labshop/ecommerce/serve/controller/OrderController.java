package com.labshop.ecommerce.serve.controller;

import com.labshop.ecommerce.serve.dto.request.CreateOrderRequest;
import com.labshop.ecommerce.serve.dto.response.CheckoutResponse;
import com.labshop.ecommerce.serve.dto.response.OrderResponse;
import com.labshop.ecommerce.serve.entity.User;
import com.labshop.ecommerce.serve.security.UserPrincipal;
import com.labshop.ecommerce.serve.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public ResponseEntity<CheckoutResponse> create(@Valid @RequestBody CreateOrderRequest request,
                                                    @AuthenticationPrincipal UserPrincipal principal) {
        User customer = new User();
        customer.setId(principal.getUserId());
        return ResponseEntity.ok(orderService.createOrder(request, customer));
    }

    @GetMapping("/{orderNo}")
    public ResponseEntity<OrderResponse> getByOrderNo(@PathVariable String orderNo) {
        return ResponseEntity.ok(orderService.getByOrderNo(orderNo));
    }

    @GetMapping
    public ResponseEntity<List<OrderResponse>> getMyOrders(@AuthenticationPrincipal UserPrincipal principal) {
        User customer = new User();
        customer.setId(principal.getUserId());
        return ResponseEntity.ok(orderService.getMyOrders(customer));
    }
}
