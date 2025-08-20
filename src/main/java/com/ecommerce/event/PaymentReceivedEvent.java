package com.ecommerce.event;

import com.ecommerce.processor.EventProcessor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.Instant;

@Getter
@Setter
@NoArgsConstructor
public class PaymentReceivedEvent extends Event {
    private double amountPaid;

    public PaymentReceivedEvent(String eventId, Instant timestamp, String orderId, double amountPaid) {
        super(eventId, timestamp, orderId);
        this.amountPaid = amountPaid;
    }

    @Override
    public void process(EventProcessor processor) {
        processor.processPaymentReceivedEvent(this);
    }
} 