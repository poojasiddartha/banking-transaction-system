package com.banking.account.kafka;

import com.banking.account.kafka.events.AmountCreditedEvent;
import com.banking.account.kafka.events.AmountDebitedEvent;
import com.banking.account.kafka.events.TransferCompensatedEvent;
import com.banking.account.kafka.events.TransferFailedEvent;
import com.banking.account.kafka.events.TransferInitiatedEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class TransferEventConsumer {

    @KafkaListener(
            topics = KafkaTopics.TRANSFER_INITIATED,
            groupId = "account-group",
            properties = {
                    "spring.json.value.default.type=com.banking.account.kafka.events.TransferInitiatedEvent"
            }
    )
    public void consumeTransferInitiated(TransferInitiatedEvent event) {

        System.out.println("\n=================================================");
        System.out.println("TRANSFER_INITIATED EVENT RECEIVED");
        System.out.println("=================================================");
        System.out.println("Event ID        : " + event.getEventId());
        System.out.println("Transaction ID  : " + event.getTransactionId());
        System.out.println("From Account    : " + event.getFromAccount());
        System.out.println("To Account      : " + event.getToAccount());
        System.out.println("Amount          : " + event.getAmount());
        System.out.println("Event Type      : " + event.getEventType());
        System.out.println("=================================================\n");
    }

    @KafkaListener(
            topics = KafkaTopics.AMOUNT_DEBITED,
            groupId = "account-group",
            properties = {
                    "spring.json.value.default.type=com.banking.account.kafka.events.AmountDebitedEvent"
            }
    )
    public void consumeAmountDebited(AmountDebitedEvent event) {

        System.out.println("\n=================================================");
        System.out.println("AMOUNT_DEBITED EVENT RECEIVED");
        System.out.println("=================================================");
        System.out.println("Event ID        : " + event.getEventId());
        System.out.println("Transaction ID  : " + event.getTransactionId());
        System.out.println("Account Number  : " + event.getAccountNumber());
        System.out.println("Amount          : " + event.getAmount());
        System.out.println("Event Type      : " + event.getEventType());
        System.out.println("=================================================\n");
    }

    @KafkaListener(
            topics = KafkaTopics.AMOUNT_CREDITED,
            groupId = "account-group",
            properties = {
                    "spring.json.value.default.type=com.banking.account.kafka.events.AmountCreditedEvent"
            }
    )
    public void consumeAmountCredited(AmountCreditedEvent event) {

        System.out.println("\n=================================================");
        System.out.println("AMOUNT_CREDITED EVENT RECEIVED");
        System.out.println("=================================================");
        System.out.println("Event ID        : " + event.getEventId());
        System.out.println("Transaction ID  : " + event.getTransactionId());
        System.out.println("Account Number  : " + event.getAccountNumber());
        System.out.println("Amount          : " + event.getAmount());
        System.out.println("Event Type      : " + event.getEventType());
        System.out.println("=================================================\n");
    }

    @KafkaListener(
            topics = KafkaTopics.TRANSFER_FAILED,
            groupId = "account-group",
            properties = {
                    "spring.json.value.default.type=com.banking.account.kafka.events.TransferFailedEvent"
            }
    )
    public void consumeTransferFailed(TransferFailedEvent event) {

        System.out.println("\n=================================================");
        System.out.println("TRANSFER_FAILED EVENT RECEIVED");
        System.out.println("=================================================");
        System.out.println("Event ID        : " + event.getEventId());
        System.out.println("Transaction ID  : " + event.getTransactionId());
        System.out.println("Reason          : " + event.getReason());
        System.out.println("Event Type      : " + event.getEventType());
        System.out.println("=================================================\n");
    }

    @KafkaListener(
            topics = KafkaTopics.TRANSFER_COMPENSATED,
            groupId = "account-group",
            properties = {
                    "spring.json.value.default.type=com.banking.account.kafka.events.TransferCompensatedEvent"
            }
    )
    public void consumeTransferCompensated(TransferCompensatedEvent event) {

        System.out.println("\n=================================================");
        System.out.println("TRANSFER_COMPENSATED EVENT RECEIVED");
        System.out.println("=================================================");
        System.out.println("Event ID        : " + event.getEventId());
        System.out.println("Transaction ID  : " + event.getTransactionId());
        System.out.println("Account Number  : " + event.getAccountNumber());
        System.out.println("Refund Amount   : " + event.getRefundedAmount());
        System.out.println("Reason          : " + event.getReason());
        System.out.println("Event Type      : " + event.getEventType());
        System.out.println("=================================================\n");
    }
}