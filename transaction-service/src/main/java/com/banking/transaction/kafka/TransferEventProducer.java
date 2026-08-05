package com.banking.transaction.kafka;

import com.banking.transaction.kafka.events.AmountCreditedEvent;
import com.banking.transaction.kafka.events.AmountDebitedEvent;
import com.banking.transaction.kafka.events.TransferCompensatedEvent;
import com.banking.transaction.kafka.events.TransferFailedEvent;
import com.banking.transaction.kafka.events.TransferInitiatedEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class TransferEventProducer {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public TransferEventProducer(KafkaTemplate<String, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    // TRANSFER_INITIATED
    public void publishTransferInitiated(TransferInitiatedEvent event) {

        kafkaTemplate.send(
                KafkaTopics.TRANSFER_INITIATED,
                event.getTransactionId(),
                event
        );

        System.out.println("\n====================================");
        System.out.println("KAFKA EVENT PUBLISHED");
        System.out.println("EVENT           : TRANSFER_INITIATED");
        System.out.println("TRANSACTION ID  : " + event.getTransactionId());
        System.out.println("FROM ACCOUNT    : " + event.getFromAccount());
        System.out.println("TO ACCOUNT      : " + event.getToAccount());
        System.out.println("AMOUNT          : " + event.getAmount());
        System.out.println("====================================\n");
    }

    // AMOUNT_DEBITED
    public void publishAmountDebited(AmountDebitedEvent event) {

        kafkaTemplate.send(
                KafkaTopics.AMOUNT_DEBITED,
                event.getTransactionId(),
                event
        );

        System.out.println("\n====================================");
        System.out.println("KAFKA EVENT PUBLISHED");
        System.out.println("EVENT           : AMOUNT_DEBITED");
        System.out.println("TRANSACTION ID  : " + event.getTransactionId());
        System.out.println("ACCOUNT         : " + event.getAccountNumber());
        System.out.println("AMOUNT          : " + event.getAmount());
        System.out.println("====================================\n");
    }

    // AMOUNT_CREDITED
    public void publishAmountCredited(AmountCreditedEvent event) {

        kafkaTemplate.send(
                KafkaTopics.AMOUNT_CREDITED,
                event.getTransactionId(),
                event
        );

        System.out.println("\n====================================");
        System.out.println("KAFKA EVENT PUBLISHED");
        System.out.println("EVENT           : AMOUNT_CREDITED");
        System.out.println("TRANSACTION ID  : " + event.getTransactionId());
        System.out.println("ACCOUNT         : " + event.getAccountNumber());
        System.out.println("AMOUNT          : " + event.getAmount());
        System.out.println("====================================\n");
    }

    // TRANSFER_FAILED
    public void publishTransferFailed(TransferFailedEvent event) {

        kafkaTemplate.send(
                KafkaTopics.TRANSFER_FAILED,
                event.getTransactionId(),
                event
        );

        System.out.println("\n====================================");
        System.out.println("KAFKA EVENT PUBLISHED");
        System.out.println("EVENT           : TRANSFER_FAILED");
        System.out.println("TRANSACTION ID  : " + event.getTransactionId());
        System.out.println("REASON          : " + event.getReason());
        System.out.println("====================================\n");
    }

    // TRANSFER_COMPENSATED
    public void publishTransferCompensated(TransferCompensatedEvent event) {

        kafkaTemplate.send(
                KafkaTopics.TRANSFER_COMPENSATED,
                event.getTransactionId(),
                event
        );

        System.out.println("\n====================================");
        System.out.println("KAFKA EVENT PUBLISHED");
        System.out.println("EVENT           : TRANSFER_COMPENSATED");
        System.out.println("TRANSACTION ID  : " + event.getTransactionId());
        System.out.println("ACCOUNT         : " + event.getAccountNumber());
        System.out.println("REFUND AMOUNT   : " + event.getRefundedAmount());
        System.out.println("REASON          : " + event.getReason());
        System.out.println("====================================\n");
    }
}