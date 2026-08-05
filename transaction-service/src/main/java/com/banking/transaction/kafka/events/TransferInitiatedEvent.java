package com.banking.transaction.kafka.events;

public class TransferInitiatedEvent {

    private String eventId;
    private String transactionId;
    private String fromAccount;
    private String toAccount;
    private double amount;
    private String eventType;

    public TransferInitiatedEvent() {
    }

    public TransferInitiatedEvent(String eventId,
                                  String transactionId,
                                  String fromAccount,
                                  String toAccount,
                                  double amount,
                                  String eventType) {
        this.eventId = eventId;
        this.transactionId = transactionId;
        this.fromAccount = fromAccount;
        this.toAccount = toAccount;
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

    public String getFromAccount() {
        return fromAccount;
    }

    public void setFromAccount(String fromAccount) {
        this.fromAccount = fromAccount;
    }

    public String getToAccount() {
        return toAccount;
    }

    public void setToAccount(String toAccount) {
        this.toAccount = toAccount;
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