package com.ecommerce.event;

import com.ecommerce.processor.EventProcessor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.Instant;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
public class ShippingScheduledEvent extends Event {
    private LocalDate shippingDate;

    public ShippingScheduledEvent(String eventId, Instant timestamp, String orderId, LocalDate shippingDate) {
        super(eventId, timestamp, orderId);
        this.shippingDate = shippingDate;
    }

    @Override
    public void process(EventProcessor processor) {
        processor.processShippingScheduledEvent(this);
    }
} 