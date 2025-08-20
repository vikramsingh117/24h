package com.ecommerce.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import lombok.Data;

@Data
@Configuration
@ConfigurationProperties(prefix = "app.test-data")
public class TestDataConfig {
    private String orderId = "ORD001";
    private String customerId = "CUST001";
    private String itemId = "ITEM001";
    private int quantity = 2;
    private double amount = 100.00;
} 