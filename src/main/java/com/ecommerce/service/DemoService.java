package com.ecommerce.service;

import com.ecommerce.config.TestDataConfig;
import com.ecommerce.event.*;
import com.ecommerce.model.OrderItem;
import com.ecommerce.processor.EventProcessor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class DemoService {
    private final EventProcessor eventProcessor;
    private final TestDataConfig testData;

    @EventListener(ApplicationReadyEvent.class)
    public void runDemo() {
        log.info("Starting order processing demo...");
        
        // 1. Create Order
        OrderCreatedEvent orderCreatedEvent = new OrderCreatedEvent(
            UUID.randomUUID().toString(),
            Instant.now(),
            testData.getOrderId(),
            testData.getCustomerId(),
            List.of(new OrderItem(testData.getItemId(), testData.getQuantity())),
            testData.getAmount()
        );
        eventProcessor.processEvent(orderCreatedEvent);
        
        // 2. Process Payment
        PaymentReceivedEvent paymentEvent = new PaymentReceivedEvent(
            UUID.randomUUID().toString(),
            Instant.now(),
            testData.getOrderId(),
            testData.getAmount()
        );
        eventProcessor.processEvent(paymentEvent);
        
        // 3. Schedule Shipping
        ShippingScheduledEvent shippingEvent = new ShippingScheduledEvent(
            UUID.randomUUID().toString(),
            Instant.now(),
            testData.getOrderId(),
            LocalDate.now().plusDays(1)
        );
        eventProcessor.processEvent(shippingEvent);
        
        log.info("Demo completed successfully!");
    }
} 