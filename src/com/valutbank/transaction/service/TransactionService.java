package com.valutbank.transaction.service;

import com.valutbank.transaction.enums.TransactionChannel;
import com.valutbank.transaction.enums.TransactionStatus;
import com.valutbank.transaction.enums.TransactionType;
import com.valutbank.transaction.model.Transaction;
import com.valutbank.transaction.processor.DepositProcessor;
import com.valutbank.transaction.processor.TransactionProcessor;
import com.valutbank.transaction.processor.TransferProcessor;
import com.valutbank.transaction.processor.WithdrawalProcessor;
import com.valutbank.transaction.repository.TransactionRepository;

import java.math.BigDecimal;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class TransactionService {

    private final TransactionRepository transactionRepository;
    private final TransactionIdGenerator transactionIdGenerator;
    private final Map<TransactionType, TransactionProcessor> processorMap;

    public TransactionService(TransactionRepository transactionRepository,
                              TransactionIdGenerator transactionIdGenerator,
                              DepositProcessor depositProcessor,
                              WithdrawalProcessor withdrawalProcessor,
                              TransferProcessor transferProcessor) {
        this.transactionRepository = Objects.requireNonNull(transactionRepository);
        this.transactionIdGenerator = Objects.requireNonNull(transactionIdGenerator);
        Objects.requireNonNull(depositProcessor);
        Objects.requireNonNull(withdrawalProcessor);
        Objects.requireNonNull(transferProcessor);

        this.processorMap = new EnumMap<>(TransactionType.class);
        processorMap.put(TransactionType.DEPOSIT, depositProcessor);
        processorMap.put(TransactionType.WITHDRAWAL, withdrawalProcessor);
        processorMap.put(TransactionType.TRANSFER, transferProcessor);
    }

    public Transaction processTransaction(String accountNum,
                                          String relatedAccountNum,
                                          TransactionType transactionType,
                                          BigDecimal amount,
                                          TransactionChannel channel,
                                          String description) {
        validateTransactionRequest(
                accountNum,
                relatedAccountNum,
                transactionType,
                amount,
                channel,
                description
        );

        String transactionId = transactionIdGenerator.generateTransactionId();
        String referenceNumber = transactionIdGenerator.generateReferenceId();

        Transaction transaction = new Transaction(transactionId,referenceNumber,accountNum,
                relatedAccountNum,transactionType,amount,channel,description);



        TransactionProcessor processor = processorMap.get(transactionType);

        if(processor == null){
            throw new IllegalArgumentException("No processor registered for:"+transactionType);
        }
        transactionRepository.save(transaction);
        try {
            processor.process(transaction);
            transaction.updateStatus(TransactionStatus.SUCCESS);

            return transaction;
        }catch (RuntimeException exception){
            transaction.updateStatus(TransactionStatus.FAILED);
            throw exception;
        }


    }
    public void validateTransactionRequest(
            String accountNum,
            String relatedAccountNum,
            TransactionType transactionType,
            BigDecimal amount,
            TransactionChannel channel,
            String description
    ){
        if (accountNum == null || accountNum.isBlank()) {
            throw new IllegalArgumentException("Account number cannot be empty");
        }

        if (transactionType == null) {
            throw new IllegalArgumentException("Transaction type cannot be null");
        }

        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Transaction amount must be greater than zero");
        }

        if (channel == null) {
            throw new IllegalArgumentException("Transaction channel cannot be null");
        }

        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("Transaction description cannot be empty");
        }
        if(transactionType == TransactionType.TRANSFER){
            if(relatedAccountNum == null || relatedAccountNum.isBlank()){
                throw new IllegalArgumentException("Receiver account number can not be empty");

            }
            if(accountNum.equals(relatedAccountNum)){
                throw new IllegalArgumentException("cannot transfer money tp the same account ");
            }
        } else if (relatedAccountNum!=null) {
            throw new IllegalArgumentException("related account number is only allowed for transfer");

        }
    }
    public List<Transaction> getAllTransactions() {
        return transactionRepository.findAll();
    }
    public List<Transaction> getAccountHistory(String accountNum) {

        if (accountNum == null || accountNum.isBlank()) {
            throw new IllegalArgumentException(
                    "Account number cannot be empty"
            );
        }

        return transactionRepository.findByAccountNum(accountNum);
    }
    }
