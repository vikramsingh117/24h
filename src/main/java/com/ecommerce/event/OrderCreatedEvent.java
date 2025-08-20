package com.ecommerce.event;

import com.ecommerce.model.OrderItem;
import com.ecommerce.processor.EventProcessor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.Instant;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class OrderCreatedEvent extends Event {
    private String customerId;
    private List<OrderItem> items;
    private double totalAmount;

    public OrderCreatedEvent(String eventId, Instant timestamp, String orderId, 
                           String customerId, List<OrderItem> items, double totalAmount) {
        super(eventId, timestamp, orderId);
        this.customerId = customerId;
        this.items = items;
        this.totalAmount = totalAmount;
    }

    @Override
    public void process(EventProcessor processor) {
        processor.processOrderCreatedEvent(this);
    }
} 