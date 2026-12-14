package com.example.evidence.collection.model;

import java.time.Instant;

public record TradeFailureEventDto(
    String eventId, 
    String tradeId, 
    String serviceName, 
    String errorCode, 
    String errorMessage, 
    Instant timeStamp
) {}
