package com.valutbank.transaction.processor;

import com.valutbank.bankservice.BankingService;
import com.valutbank.transaction.enums.TransactionType;
import com.valutbank.transaction.model.Transaction;

import java.util.Objects;

public class DepositProcessor implements TransactionProcessor {
    private final BankingService bankingService;
    public DepositProcessor(BankingService bankingService){
        this.bankingService = Objects.requireNonNull(bankingService,"BankingSErvice cannot be null");
    }

    @Override
    public void process(Transaction transaction){
        Objects.requireNonNull(transaction,"Transaction cannot be null");
        if(transaction.getTransactionType() != TransactionType.DEPOSIT){
            throw new IllegalArgumentException("Invalid transaction type for DepositProcessor");
        }

        bankingService.deposit(transaction.getAccountNum(),transaction.getAmount());
    }
}
