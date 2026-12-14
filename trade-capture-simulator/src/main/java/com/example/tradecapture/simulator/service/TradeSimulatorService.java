package com.example.tradecapture.simulator.service;

import com.example.tradecapture.simulator.model.TradeFailureEvent;
import com.example.tradecapture.simulator.producer.KafkaProducer;

import tools.jackson.databind.ObjectMapper;

import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Service
public class TradeSimulatorService {

    private final List<TradeFailureEvent> failures = generateFailures();
    private final KafkaProducer kafkaProducer;
    private final ObjectMapper objectMapper;
    
    public TradeSimulatorService(KafkaProducer kafkaProducer) {
        this.kafkaProducer = kafkaProducer;
        this.objectMapper = new ObjectMapper();
    }

    public List<TradeFailureEvent> getFailures() {
        return failures;
    }

    private List<TradeFailureEvent> generateFailures() {
        var events = new ArrayList<TradeFailureEvent>();
        addFailures(events, 20, "trade-booking-svc",
                "DB_TIMEOUT", "Database write timed out");
        addFailures(events, 7, "security-enrichment-svc",
                "SECURITY_NOT_FOUND", "Security reference data not found");
        addFailures(events, 3, "trade-publisher-svc",
                "PUBLISH_TIMEOUT", "Publish acknowledgment timed out");
        return List.copyOf(events);
    }

    private void addFailures(List<TradeFailureEvent> events, int count,
            String service, String code, String message) {
        Instant start = Instant.parse("2026-12-10T14:30:00Z");
        for (int i = 0; i < count; i++) {
            int id = events.size() + 1;
            events.add(new TradeFailureEvent(
                    "EVT-%03d".formatted(id), "TRD-%03d".formatted(id),
                    service, code, message, start.plusSeconds(id - 1)));
        }
    }

    public void publishFailures() {
        for (TradeFailureEvent failure : failures) {
            String key = failure.tradeId();
            String request = objectMapper.writeValueAsString(failure);
            kafkaProducer.sendToKafka(key, request);
        }
    }
}
