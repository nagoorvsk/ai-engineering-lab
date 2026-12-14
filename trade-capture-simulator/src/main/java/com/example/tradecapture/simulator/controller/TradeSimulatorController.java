package com.example.tradecapture.simulator.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.tradecapture.simulator.model.TradeFailureEvent;
import com.example.tradecapture.simulator.service.TradeSimulatorService;

@RestController
@RequestMapping("/api/trades")
public class TradeSimulatorController {

    private final TradeSimulatorService simulatorService;

    public TradeSimulatorController(TradeSimulatorService simulatorService) {
        this.simulatorService = simulatorService;
    }

    @GetMapping("/failures")
    public List<TradeFailureEvent> getFailureEvents(){
        
        return simulatorService.getFailures();
    }

    @PostMapping("/failures/publish")
    public ResponseEntity<Void> publishFailures() {
        simulatorService.publishFailures();
        return ResponseEntity.accepted().build();
    }

}
