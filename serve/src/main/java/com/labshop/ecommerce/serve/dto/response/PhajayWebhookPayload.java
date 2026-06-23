package com.labshop.ecommerce.serve.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.math.BigDecimal;

public class PhajayWebhookPayload {
    private String paymentMethod;
    private String linkCode;
    private String transactionId;
    private String orderNo;
    private BigDecimal txnAmount;
    private String status;

    public PhajayWebhookPayload() {}

    public PhajayWebhookPayload(String paymentMethod, String linkCode, String transactionId, String orderNo, BigDecimal txnAmount, String status) {
        this.paymentMethod = paymentMethod;
        this.linkCode = linkCode;
        this.transactionId = transactionId;
        this.orderNo = orderNo;
        this.txnAmount = txnAmount;
        this.status = status;
    }

    public String getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }
    public String getLinkCode() { return linkCode; }
    public void setLinkCode(String linkCode) { this.linkCode = linkCode; }
    public String getTransactionId() { return transactionId; }
    public void setTransactionId(String transactionId) { this.transactionId = transactionId; }
    public String getOrderNo() { return orderNo; }
    public void setOrderNo(String orderNo) { this.orderNo = orderNo; }
    public BigDecimal getTxnAmount() { return txnAmount; }
    public void setTxnAmount(BigDecimal txnAmount) { this.txnAmount = txnAmount; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
