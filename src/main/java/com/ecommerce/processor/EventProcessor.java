package com.ecommerce.processor;

import com.ecommerce.event.*;
import com.ecommerce.model.Order;
import com.ecommerce.model.OrderStatus;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@Service
public class EventProcessor {
    private final Map<String, Order> orders = new HashMap<>();

    public void processEvent(Event event) {
        log.info("Processing event: {} for order: {}", 
            event.getClass().getSimpleName(), 
            event.getOrderId());
        event.process(this);
    }

    public void processOrderCreatedEvent(OrderCreatedEvent event) {
        Order order = new Order(
            event.getOrderId(),
            event.getCustomerId(),
            event.getItems(),
            event.getTotalAmount()
        );
        orders.put(order.getOrderId(), order);
        log.info("Order created: {}", order.getOrderId());
    }

    public void processPaymentReceivedEvent(PaymentReceivedEvent event) {
        Order order = orders.get(event.getOrderId());
        if (order != null && event.getAmountPaid() >= order.getTotalAmount()) {
            order.setStatus(OrderStatus.PAID);
            log.info("Payment received for order: {}", order.getOrderId());
        }
    }

    public void processShippingScheduledEvent(ShippingScheduledEvent event) {
        Order order = orders.get(event.getOrderId());
        if (order != null && order.getStatus() == OrderStatus.PAID) {
            order.setStatus(OrderStatus.SHIPPED);
            log.info("Shipping scheduled for order: {}", order.getOrderId());
        }
    }

    public void processOrderCancelledEvent(OrderCancelledEvent event) {
        Order order = orders.get(event.getOrderId());
        if (order != null && order.getStatus() != OrderStatus.SHIPPED) {
            order.setStatus(OrderStatus.CANCELLED);
            log.info("Order cancelled: {}", order.getOrderId());
        }
    }

    public Order getOrder(String orderId) {
        return orders.get(orderId);
    }
} 