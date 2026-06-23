package com.labshop.ecommerce.serve.service.phajay;

import com.labshop.ecommerce.serve.config.PhajayConfig;
import com.labshop.ecommerce.serve.dto.response.PhajayLinkResponse;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.math.BigDecimal;
import java.util.Base64;
import java.util.Map;

@Service
public class PhajayClient {

    private final PhajayConfig phajayConfig;
    private final WebClient.Builder webClientBuilder;

    public PhajayClient(PhajayConfig phajayConfig, WebClient.Builder webClientBuilder) {
        this.phajayConfig = phajayConfig;
        this.webClientBuilder = webClientBuilder;
    }

    public PhajayLinkResponse createPaymentLink(String orderNo, BigDecimal amount, String description) {
        String auth = Base64.getEncoder().encodeToString(
                phajayConfig.getSecretKey().getBytes());

        Map<String, Object> body = Map.of(
                "orderNo", orderNo,
                "amount", amount.toString(),
                "description", description
        );

        return webClientBuilder.build()
                .post()
                .uri(phajayConfig.getBaseUrl() + "/v1/api/link/payment-link")
                .header("Authorization", "Basic " + auth)
                .bodyValue(body)
                .retrieve()
                .bodyToMono(PhajayLinkResponse.class)
                .block();
    }
}
