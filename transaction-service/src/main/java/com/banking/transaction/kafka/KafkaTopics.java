package com.banking.transaction.kafka;
public final class KafkaTopics {

    public static final String TRANSFER_INITIATED = "transfer-initiated";
    public static final String AMOUNT_DEBITED = "amount-debited";
    public static final String AMOUNT_CREDITED = "amount-credited";
    public static final String TRANSFER_FAILED = "transfer-failed";
    public static final String TRANSFER_COMPENSATED = "transfer-compensated";

    private KafkaTopics() {}
}