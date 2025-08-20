package com.ecommerce.event;

import com.ecommerce.processor.EventProcessor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.Instant;

@Getter
@Setter
@NoArgsConstructor
public class OrderCancelledEvent extends Event {
    private String reason;

    public OrderCancelledEvent(String eventId, Instant timestamp, String orderId, String reason) {
        super(eventId, timestamp, orderId);
        this.reason = reason;
    }

    @Override
    public void process(EventProcessor processor) {
        processor.processOrderCancelledEvent(this);
    }
} 