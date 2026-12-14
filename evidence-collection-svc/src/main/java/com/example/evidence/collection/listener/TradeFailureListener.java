package com.example.evidence.collection.listener;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.example.evidence.collection.service.TradeBookingEventService;

@Component
public class TradeFailureListener {

    private final TradeBookingEventService tradeBookingEventService;

    public TradeFailureListener(TradeBookingEventService tradeBookingEventService) {
        this.tradeBookingEventService = tradeBookingEventService;
    }

    @KafkaListener(topics = "trade.failure.events")
    public void consumeTradeFailureEvents(String message) {
        tradeBookingEventService.populateTradeFailureEvent(message);
    }
}
