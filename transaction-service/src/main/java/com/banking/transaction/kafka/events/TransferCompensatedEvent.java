package com.banking.transaction.kafka.events;

public class TransferCompensatedEvent {

    private String eventId;
    private String transactionId;
    private String accountNumber;
    private double refundedAmount;
    private String reason;
    private String eventType;

    public TransferCompensatedEvent() {
    }

    public TransferCompensatedEvent(String eventId,
                                    String transactionId,
                                    String accountNumber,
                                    double refundedAmount,
                                    String reason,
                                    String eventType) {
        this.eventId = eventId;
        this.transactionId = transactionId;
        this.accountNumber = accountNumber;
        this.refundedAmount = refundedAmount;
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

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public double getRefundedAmount() {
        return refundedAmount;
    }

    public void setRefundedAmount(double refundedAmount) {
        this.refundedAmount = refundedAmount;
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