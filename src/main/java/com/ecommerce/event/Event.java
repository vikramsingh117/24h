package com.ecommerce.event;

import com.ecommerce.processor.EventProcessor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import java.time.Instant;

@Getter
@NoArgsConstructor
public abstract class Event {
    private String eventId;
    private Instant timestamp;
    private String orderId;

    protected Event(String eventId, Instant timestamp, String orderId) {
        this.eventId = eventId;
        this.timestamp = timestamp;
        this.orderId = orderId;
    }

    public abstract void process(EventProcessor processor);
} 