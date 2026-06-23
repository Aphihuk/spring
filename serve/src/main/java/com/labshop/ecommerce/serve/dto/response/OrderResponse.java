package com.labshop.ecommerce.serve.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class OrderResponse {
    private Long id;
    private String orderNo;
    private Long customerId;
    private BigDecimal totalAmount;
    private String status;
    private String linkCode;
    private LocalDateTime createdAt;
    private LocalDateTime paidAt;
    private List<OrderItemResponse> items;

    public OrderResponse() {}

    public OrderResponse(Long id, String orderNo, Long customerId, BigDecimal totalAmount, String status, String linkCode, LocalDateTime createdAt, LocalDateTime paidAt, List<OrderItemResponse> items) {
        this.id = id;
        this.orderNo = orderNo;
        this.customerId = customerId;
        this.totalAmount = totalAmount;
        this.status = status;
        this.linkCode = linkCode;
        this.createdAt = createdAt;
        this.paidAt = paidAt;
        this.items = items;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getOrderNo() { return orderNo; }
    public void setOrderNo(String orderNo) { this.orderNo = orderNo; }
    public Long getCustomerId() { return customerId; }
    public void setCustomerId(Long customerId) { this.customerId = customerId; }
    public BigDecimal getTotalAmount() { return totalAmount; }
    public void setTotalAmount(BigDecimal totalAmount) { this.totalAmount = totalAmount; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getLinkCode() { return linkCode; }
    public void setLinkCode(String linkCode) { this.linkCode = linkCode; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public LocalDateTime getPaidAt() { return paidAt; }
    public void setPaidAt(LocalDateTime paidAt) { this.paidAt = paidAt; }
    public List<OrderItemResponse> getItems() { return items; }
    public void setItems(List<OrderItemResponse> items) { this.items = items; }

    public static Builder builder() { return new Builder(); }
    public static class Builder {
        private Long id;
        private String orderNo;
        private Long customerId;
        private BigDecimal totalAmount;
        private String status;
        private String linkCode;
        private LocalDateTime createdAt;
        private LocalDateTime paidAt;
        private List<OrderItemResponse> items;
        public Builder id(Long id) { this.id = id; return this; }
        public Builder orderNo(String orderNo) { this.orderNo = orderNo; return this; }
        public Builder customerId(Long customerId) { this.customerId = customerId; return this; }
        public Builder totalAmount(BigDecimal totalAmount) { this.totalAmount = totalAmount; return this; }
        public Builder status(String status) { this.status = status; return this; }
        public Builder linkCode(String linkCode) { this.linkCode = linkCode; return this; }
        public Builder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public Builder paidAt(LocalDateTime paidAt) { this.paidAt = paidAt; return this; }
        public Builder items(List<OrderItemResponse> items) { this.items = items; return this; }
        public OrderResponse build() { return new OrderResponse(id, orderNo, customerId, totalAmount, status, linkCode, createdAt, paidAt, items); }
    }

    public static class OrderItemResponse {
        private Long id;
        private Long productId;
        private String productName;
        private BigDecimal unitPrice;
        private Integer quantity;

        public OrderItemResponse() {}

        public OrderItemResponse(Long id, Long productId, String productName, BigDecimal unitPrice, Integer quantity) {
            this.id = id;
            this.productId = productId;
            this.productName = productName;
            this.unitPrice = unitPrice;
            this.quantity = quantity;
        }

        public Long getId() { return id; }
        public void setId(Long id) { this.id = id; }
        public Long getProductId() { return productId; }
        public void setProductId(Long productId) { this.productId = productId; }
        public String getProductName() { return productName; }
        public void setProductName(String productName) { this.productName = productName; }
        public BigDecimal getUnitPrice() { return unitPrice; }
        public void setUnitPrice(BigDecimal unitPrice) { this.unitPrice = unitPrice; }
        public Integer getQuantity() { return quantity; }
        public void setQuantity(Integer quantity) { this.quantity = quantity; }

        public static Builder builder() { return new Builder(); }
        public static class Builder {
            private Long id;
            private Long productId;
            private String productName;
            private BigDecimal unitPrice;
            private Integer quantity;
            public Builder id(Long id) { this.id = id; return this; }
            public Builder productId(Long productId) { this.productId = productId; return this; }
            public Builder productName(String productName) { this.productName = productName; return this; }
            public Builder unitPrice(BigDecimal unitPrice) { this.unitPrice = unitPrice; return this; }
            public Builder quantity(Integer quantity) { this.quantity = quantity; return this; }
            public OrderItemResponse build() { return new OrderItemResponse(id, productId, productName, unitPrice, quantity); }
        }
    }
}
