package com.labshop.ecommerce.serve.dto.response;

public class CheckoutResponse {
    private String orderNo;
    private String redirectURL;

    public CheckoutResponse() {}

    public CheckoutResponse(String orderNo, String redirectURL) {
        this.orderNo = orderNo;
        this.redirectURL = redirectURL;
    }

    public String getOrderNo() { return orderNo; }
    public void setOrderNo(String orderNo) { this.orderNo = orderNo; }
    public String getRedirectURL() { return redirectURL; }
    public void setRedirectURL(String redirectURL) { this.redirectURL = redirectURL; }

    public static Builder builder() { return new Builder(); }
    public static class Builder {
        private String orderNo;
        private String redirectURL;
        public Builder orderNo(String orderNo) { this.orderNo = orderNo; return this; }
        public Builder redirectURL(String redirectURL) { this.redirectURL = redirectURL; return this; }
        public CheckoutResponse build() { return new CheckoutResponse(orderNo, redirectURL); }
    }
}
