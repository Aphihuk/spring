package com.labshop.ecommerce.serve.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;

public class PhajayLinkResponse {
    private String message;
    private String redirectURL;
    private String orderNo;

    public PhajayLinkResponse() {}

    public PhajayLinkResponse(String message, String redirectURL, String orderNo) {
        this.message = message;
        this.redirectURL = redirectURL;
        this.orderNo = orderNo;
    }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    public String getRedirectURL() { return redirectURL; }
    public void setRedirectURL(String redirectURL) { this.redirectURL = redirectURL; }
    public String getOrderNo() { return orderNo; }
    public void setOrderNo(String orderNo) { this.orderNo = orderNo; }
}
