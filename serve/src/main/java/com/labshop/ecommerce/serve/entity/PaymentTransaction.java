package com.labshop.ecommerce.serve.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "payment_transactions")
public class PaymentTransaction {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id", nullable = false)
    private Order order;

    @Column(name = "order_no", length = 64)
    private String orderNo;

    @Column(name = "link_code", length = 64)
    private String linkCode;

    @Column(name = "transaction_id", length = 64)
    private String transactionId;

    @Column(name = "payment_method", length = 32)
    private String paymentMethod;

    @Column(name = "txn_amount", precision = 12, scale = 2)
    private BigDecimal txnAmount;

    @Column(length = 32)
    private String status;

    @Column(name = "raw_payload", columnDefinition = "JSON")
    private String rawPayload;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() { createdAt = LocalDateTime.now(); }

    public PaymentTransaction() {}

    public PaymentTransaction(Long id, Order order, String orderNo, String linkCode, String transactionId, String paymentMethod, BigDecimal txnAmount, String status, String rawPayload, LocalDateTime createdAt) {
        this.id = id;
        this.order = order;
        this.orderNo = orderNo;
        this.linkCode = linkCode;
        this.transactionId = transactionId;
        this.paymentMethod = paymentMethod;
        this.txnAmount = txnAmount;
        this.status = status;
        this.rawPayload = rawPayload;
        this.createdAt = createdAt;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Order getOrder() { return order; }
    public void setOrder(Order order) { this.order = order; }
    public String getOrderNo() { return orderNo; }
    public void setOrderNo(String orderNo) { this.orderNo = orderNo; }
    public String getLinkCode() { return linkCode; }
    public void setLinkCode(String linkCode) { this.linkCode = linkCode; }
    public String getTransactionId() { return transactionId; }
    public void setTransactionId(String transactionId) { this.transactionId = transactionId; }
    public String getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }
    public BigDecimal getTxnAmount() { return txnAmount; }
    public void setTxnAmount(BigDecimal txnAmount) { this.txnAmount = txnAmount; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getRawPayload() { return rawPayload; }
    public void setRawPayload(String rawPayload) { this.rawPayload = rawPayload; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public static Builder builder() { return new Builder(); }
    public static class Builder {
        private Long id;
        private Order order;
        private String orderNo;
        private String linkCode;
        private String transactionId;
        private String paymentMethod;
        private BigDecimal txnAmount;
        private String status;
        private String rawPayload;
        private LocalDateTime createdAt;
        public Builder id(Long id) { this.id = id; return this; }
        public Builder order(Order order) { this.order = order; return this; }
        public Builder orderNo(String orderNo) { this.orderNo = orderNo; return this; }
        public Builder linkCode(String linkCode) { this.linkCode = linkCode; return this; }
        public Builder transactionId(String transactionId) { this.transactionId = transactionId; return this; }
        public Builder paymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; return this; }
        public Builder txnAmount(BigDecimal txnAmount) { this.txnAmount = txnAmount; return this; }
        public Builder status(String status) { this.status = status; return this; }
        public Builder rawPayload(String rawPayload) { this.rawPayload = rawPayload; return this; }
        public Builder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public PaymentTransaction build() { return new PaymentTransaction(id, order, orderNo, linkCode, transactionId, paymentMethod, txnAmount, status, rawPayload, createdAt); }
    }
}
