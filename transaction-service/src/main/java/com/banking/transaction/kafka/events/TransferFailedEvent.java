package com.banking.transaction.kafka.events;

public class TransferFailedEvent {

    private String eventId;
    private String transactionId;
    private String reason;
    private String eventType;

    public TransferFailedEvent() {
    }

    public TransferFailedEvent(String eventId,
                               String transactionId,
                               String reason,
                               String eventType) {
        this.eventId = eventId;
        this.transactionId = transactionId;
        this.reason = reason;
        this.eventType = eventType;
    }

    public String getEventId() {
        return eventId;
    }

    public void setEventId(String eventId) {
        this.eventId = eventId;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public String getEventType() {
        return eventType;
    }

    public void setEventType(String eventType) {
        this.eventType = eventType;
    }
}