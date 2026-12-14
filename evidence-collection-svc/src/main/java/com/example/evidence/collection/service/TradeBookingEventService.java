package com.example.evidence.collection.service;

import org.springframework.stereotype.Service;

import com.example.evidence.collection.entity.TradeFailureEvent;
import com.example.evidence.collection.model.TradeFailureEventDto;
import com.example.evidence.collection.repository.TradeFailureEventRepo;

import tools.jackson.databind.ObjectMapper;

@Service
public class TradeBookingEventService {

    private final TradeFailureEventRepo repo;
    private final ObjectMapper objectMapper;

    public TradeBookingEventService(TradeFailureEventRepo repo, ObjectMapper objectMapper) {
        this.repo = repo;
        this.objectMapper = objectMapper;
    }

    public void populateTradeFailureEvent(String message) {

        TradeFailureEventDto dto = objectMapper.readValue(message, TradeFailureEventDto.class);

        TradeFailureEvent entity = new TradeFailureEvent(dto.eventId(),
                dto.tradeId(),dto.serviceName(),dto.errorCode(),
                dto.errorMessage(),dto.timeStamp());

        repo.save(entity);
    }

}
