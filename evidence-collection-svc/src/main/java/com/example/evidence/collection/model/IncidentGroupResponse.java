package com.example.evidence.collection.model;

import java.util.List;

public record IncidentGroupResponse(
    String serviceName, 
    String errorCode, 
    List<TradeFailureEventDto> events
) {}
