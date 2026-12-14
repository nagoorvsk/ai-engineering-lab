package com.example.evidence.collection.entity;

import java.time.Instant;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "trade_failure_event")
public class TradeFailureEvent {

    @Id
    @Column(name = "event_id")
    private String eventId;

    @Column(name = "trade_id")
    private String tradeId;

    @Column(name = "service_name")
    private String serviceName;

    @Column(name = "error_code")
    private String errorCode;

    @Column(name = "error_message")
    private String errorMessage;

    @Column(name = "event_timestamp")
    private Instant timeStamp;

    protected TradeFailureEvent() {
    }

    public TradeFailureEvent(
            String eventId,
            String tradeId,
            String serviceName,
            String errorCode,
            String errorMessage,
            Instant timeStamp) {
        this.eventId = eventId;
        this.tradeId = tradeId;
        this.serviceName = serviceName;
        this.errorCode = errorCode;
        this.errorMessage = errorMessage;
        this.timeStamp = timeStamp;
    }

    public String getEventId() {
        return eventId;
    }

    public void setEventId(String eventId) {
        this.eventId = eventId;
    }

    public String getTradeId() {
        return tradeId;
    }

    public void setTradeId(String tradeId) {
        this.tradeId = tradeId;
    }

    public String getServiceName() {
        return serviceName;
    }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }

    public String getErrorCode() {
        return errorCode;
    }

    public void setErrorCode(String errorCode) {
        this.errorCode = errorCode;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    public Instant getTimeStamp() {
        return timeStamp;
    }

    public void setTimeStamp(Instant timeStamp) {
        this.timeStamp = timeStamp;
    }

    



}
