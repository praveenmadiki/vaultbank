package com.valutbank.transaction.processor;

import com.valutbank.bankservice.BankingService;
import com.valutbank.transaction.enums.TransactionType;
import com.valutbank.transaction.model.Transaction;

import java.util.Objects;

public class TransferProcessor implements TransactionProcessor {
        private final BankingService bankingService;
        public TransferProcessor(BankingService bankingService){
            this.bankingService = Objects.requireNonNull(bankingService,"BankingSErvice cannot be null");
        }

        @Override
        public void process(Transaction transaction){
            Objects.requireNonNull(transaction,"Transaction cannot be null");
            if(transaction.getTransactionType() != TransactionType.TRANSFER){
                throw new IllegalArgumentException("Invalid transaction type for TransferProcessor");
            }

            bankingService.transfer(transaction.getAccountNum(),transaction.getRelatedAccountNum(),transaction.getAmount());
        }
    }


