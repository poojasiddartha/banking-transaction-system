package com.banking.transaction.service;

import com.banking.transaction.kafka.TransferEventProducer;
import com.banking.transaction.kafka.events.*;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class TransferService {

    private final TransferEventProducer producer;

    public TransferService(TransferEventProducer producer) {
        this.producer = producer;
    }

    public String transfer(String fromAccount,
                           String toAccount,
                           double amount) {

        String transactionId = UUID.randomUUID().toString();

        try {

            // =====================================
            // 1. TRANSFER INITIATED
            // =====================================

            producer.publishTransferInitiated(
                    new TransferInitiatedEvent(
                            UUID.randomUUID().toString(),
                            transactionId,
                            fromAccount,
                            toAccount,
                            amount,
                            "TRANSFER_INITIATED"
                    )
            );


            Thread.sleep(1000);


            // =====================================
            // 2. CHECK BALANCE
            // Simulating insufficient balance
            // =====================================

            double availableBalance = 10000;

            if (amount > availableBalance) {

                producer.publishTransferFailed(
                        new TransferFailedEvent(
                                UUID.randomUUID().toString(),
                                transactionId,
                                "Insufficient Balance",
                                "TRANSFER_FAILED"
                        )
                );

                return "Transfer Failed";
            }


            // =====================================
            // 3. AMOUNT DEBITED
            // =====================================

            producer.publishAmountDebited(
                    new AmountDebitedEvent(
                            UUID.randomUUID().toString(),
                            transactionId,
                            fromAccount,
                            amount,
                            "AMOUNT_DEBITED"
                    )
            );


            Thread.sleep(1000);


            // =====================================
            // 4. SIMULATE CREDIT FAILURE
            // Use toAccount=FAIL from Postman
            // =====================================

            if (toAccount.equalsIgnoreCase("FAIL")) {

                throw new RuntimeException(
                        "Credit service unavailable"
                );
            }


            // =====================================
            // 5. AMOUNT CREDITED
            // =====================================

            producer.publishAmountCredited(
                    new AmountCreditedEvent(
                            UUID.randomUUID().toString(),
                            transactionId,
                            toAccount,
                            amount,
                            "AMOUNT_CREDITED"
                    )
            );


            return "Transfer Successful";


        } catch (Exception e) {


            // =====================================
            // 6. COMPENSATION EVENT
            // Saga rollback
            // =====================================

            producer.publishTransferCompensated(
                    new TransferCompensatedEvent(
                            UUID.randomUUID().toString(),
                            transactionId,
                            fromAccount,
                            amount,
                            "Credit Failed. Amount Refunded",
                            "TRANSFER_COMPENSATED"
                    )
            );


            return "Transfer Compensated";
        }
    }
}