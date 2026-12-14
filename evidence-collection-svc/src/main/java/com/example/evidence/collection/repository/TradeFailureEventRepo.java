package com.example.evidence.collection.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.evidence.collection.entity.TradeFailureEvent;

public interface TradeFailureEventRepo extends JpaRepository<TradeFailureEvent,String> {

}
