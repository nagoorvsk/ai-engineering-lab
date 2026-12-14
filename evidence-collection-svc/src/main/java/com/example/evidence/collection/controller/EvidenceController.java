package com.example.evidence.collection.controller;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.evidence.collection.model.IncidentGroupResponse;
import com.example.evidence.collection.service.IncidentGroupingService;

@RestController
@RequestMapping("/api/incidents")
public class EvidenceController {

    private final IncidentGroupingService iGroupingService;

    public EvidenceController(IncidentGroupingService iGroupingService) {
        this.iGroupingService = iGroupingService;
    }

    @GetMapping("/groups")
    public List<IncidentGroupResponse> getGrouppingEvents(){
        return iGroupingService.getIncidentGroups();
    }

}
