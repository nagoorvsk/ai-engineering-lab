package com.example.tradecapture.simulator.service;

import com.example.tradecapture.simulator.model.TradeFailureEvent;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
public class TradeSimulatorService {

    private final List<TradeFailureEvent> failures = List.of(new TradeFailureEvent("EVT-001",
            "TRD-001",
            "trade-booking-svc",
            "DB_TIMEOUT",
            "Database write timed out",
            Instant.parse("2026-12-10T14:30:00Z")
        )
    );

    public List<TradeFailureEvent> getFailures(){
        return failures;
    }

}
