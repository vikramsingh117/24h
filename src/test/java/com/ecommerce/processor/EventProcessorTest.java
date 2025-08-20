package com.ecommerce.processor;

import com.ecommerce.event.OrderCreatedEvent;
import com.ecommerce.event.PaymentReceivedEvent;
import com.ecommerce.model.Order;
import com.ecommerce.model.OrderItem;
import com.ecommerce.model.OrderStatus;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class EventProcessorTest {

    private EventProcessor eventProcessor;

    @BeforeEach
    void setUp() {
        eventProcessor = new EventProcessor();
    }

    @Test
    void whenOrderCreated_thenStatusIsPending() {
        // Given
        OrderCreatedEvent event = new OrderCreatedEvent(
            "e1",
            Instant.now(),
            "ORD001",
            "CUST001",
            List.of(new OrderItem("ITEM1", 1)),
            100.00
        );

        // When
        eventProcessor.processEvent(event);

        // Then
        Order order = eventProcessor.getOrder("ORD001");
        assertNotNull(order);
        assertEquals(OrderStatus.PENDING, order.getStatus());
        assertEquals(100.00, order.getTotalAmount());
    }

    @Test
    void whenFullPaymentReceived_thenStatusIsPaid() {
        // Given
        OrderCreatedEvent createEvent = new OrderCreatedEvent(
            "e1",
            Instant.now(),
            "ORD001",
            "CUST001",
            List.of(new OrderItem("ITEM1", 1)),
            100.00
        );
        eventProcessor.processEvent(createEvent);

        // When
        PaymentReceivedEvent paymentEvent = new PaymentReceivedEvent(
            "e2",
            Instant.now(),
            "ORD001",
            100.00
        );
        eventProcessor.processEvent(paymentEvent);

        // Then
        Order order = eventProcessor.getOrder("ORD001");
        assertEquals(OrderStatus.PAID, order.getStatus());
    }

    @Test
    void whenPartialPaymentReceived_thenStatusRemainsUnchanged() {
        // Given
        OrderCreatedEvent createEvent = new OrderCreatedEvent(
            "e1",
            Instant.now(),
            "ORD001",
            "CUST001",
            List.of(new OrderItem("ITEM1", 1)),
            100.00
        );
        eventProcessor.processEvent(createEvent);

        // When
        PaymentReceivedEvent partialPaymentEvent = new PaymentReceivedEvent(
            "e2",
            Instant.now(),
            "ORD001",
            50.00
        );
        eventProcessor.processEvent(partialPaymentEvent);

        // Then
        Order order = eventProcessor.getOrder("ORD001");
        assertEquals(OrderStatus.PENDING, order.getStatus());
    }
} 