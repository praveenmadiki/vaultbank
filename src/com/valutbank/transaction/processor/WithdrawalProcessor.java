package com.valutbank.transaction.processor;

import com.valutbank.bankservice.BankingService;
import com.valutbank.transaction.enums.TransactionType;
import com.valutbank.transaction.model.Transaction;

import java.util.Objects;

public class WithdrawalProcessor implements TransactionProcessor{
    private final BankingService bankingService;

    public WithdrawalProcessor(BankingService bankingService){
        this.bankingService = Objects.requireNonNull(bankingService,"Banking cannot be null");
    }
    @Override
    public void process(Transaction transaction){
        Objects.requireNonNull(transaction,"Transaction cannot be empty");
        if(transaction.getTransactionType()!= TransactionType.WITHDRAWAL){
            throw new IllegalArgumentException("Invalid transaction type for WithdrawalProcessor");
        }
        bankingService.withdraw(transaction.getAccountNum(), transaction.getAmount());
    }

}
