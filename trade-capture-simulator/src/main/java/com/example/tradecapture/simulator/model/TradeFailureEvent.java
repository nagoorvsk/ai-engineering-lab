package com.example.tradecapture.simulator.model;

import java.time.Instant;

public record TradeFailureEvent(
    String eventId, 
    String tradeId, 
    String serviceName, 
    String errorCode, 
    String errorMessage, 
    Instant timeStamp
) {}