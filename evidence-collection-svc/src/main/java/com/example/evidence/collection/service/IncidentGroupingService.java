package com.example.evidence.collection.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.example.evidence.collection.entity.TradeFailureEvent;
import com.example.evidence.collection.model.IncidentGroupKey;
import com.example.evidence.collection.model.IncidentGroupResponse;
import com.example.evidence.collection.model.TradeFailureEventDto;
import com.example.evidence.collection.repository.TradeFailureEventRepo;

@Service
public class IncidentGroupingService {

    private final TradeFailureEventRepo repo;

    public IncidentGroupingService(TradeFailureEventRepo repo) {
        this.repo = repo;
    }

    public Map<IncidentGroupKey, List<TradeFailureEventDto>> getGroupedEvents() {

        List<TradeFailureEventDto> events = fetchFailureEvents();
        return groupEvents(events);
    }

    public List<TradeFailureEventDto> fetchFailureEvents() {

        List<TradeFailureEventDto> events = new ArrayList<>();

        List<TradeFailureEvent> failureVents = repo.findAll();

        for (TradeFailureEvent failureEvent : failureVents) {

            TradeFailureEventDto event = new TradeFailureEventDto(
                    failureEvent.getEventId(),
                    failureEvent.getTradeId(),
                    failureEvent.getServiceName(),
                    failureEvent.getErrorCode(),
                    failureEvent.getErrorMessage(),
                    failureEvent.getTimeStamp());

            events.add(event);

        }
        return events;
    }

    public Map<IncidentGroupKey, List<TradeFailureEventDto>> groupEvents(List<TradeFailureEventDto> events) {

        Map<IncidentGroupKey, List<TradeFailureEventDto>> groups = new HashMap<>();

        for (TradeFailureEventDto event : events) {
            IncidentGroupKey key = new IncidentGroupKey(event.serviceName(), event.errorCode());
            groups.computeIfAbsent(key, k -> new ArrayList<>()).add(event);
        }

        return groups;
    }

    public List<IncidentGroupResponse> getIncidentGroups() {

        Map<IncidentGroupKey, List<TradeFailureEventDto>> groups = getGroupedEvents();

        List<IncidentGroupResponse> response = new ArrayList<>();

        for (var entry : groups.entrySet()) {

            IncidentGroupKey key = entry.getKey();

            IncidentGroupResponse group = new IncidentGroupResponse(
                    key.serviceName(),
                    key.errorCode(),
                    entry.getValue());

            response.add(group);

        }
        return response;
    }
}