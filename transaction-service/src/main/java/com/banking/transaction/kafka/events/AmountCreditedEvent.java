package com.banking.transaction.kafka.events;

public class AmountCreditedEvent {

    private String eventId;
    private String transactionId;
    private String accountNumber;
    private double amount;
    private String eventType;

    public AmountCreditedEvent() {
    }

    public AmountCreditedEvent(String eventId,
                               String transactionId,
                               String accountNumber,
                               double amount,
                               String eventType) {
        this.eventId = eventId;
        this.transactionId = transactionId;
        this.accountNumber = accountNumber;
        this.amount = amount;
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

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getEventType() {
        return eventType;
    }

    public void setEventType(String eventType) {
        this.eventType = eventType;
    }
}