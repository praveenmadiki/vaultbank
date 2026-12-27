package com.valutbank.transaction.repository;

import com.valutbank.transaction.model.Transaction;


import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Optional;

public class TransactionRepository {
    private final HashMap<String, Transaction> transactions = new HashMap<>();
    public void save(Transaction transaction) {

        if (transaction == null) {
            throw new IllegalArgumentException("Transaction cannot be null");
        }

        if (existsByTransactionId(transaction.getTransactionId())) {
            throw new IllegalStateException("Transaction already exists");
        }

        for (Transaction existing : transactions.values()) {
            if (existing.getReferenceNumber()
                    .equalsIgnoreCase(transaction.getReferenceNumber())) {
                throw new IllegalStateException("Reference number already exists");
            }
        }

        transactions.put(transaction.getTransactionId(), transaction);
    }
    //find by transaction Id
public Optional<Transaction> findByTransactionId(String transactionId){
        //Transaction transaction = transactions.get(transactionId);

        if(transactionId == null || transactionId.isBlank()){
            throw new IllegalArgumentException("Transaction not found");
        }
        return Optional.ofNullable(transactions.get(transactionId));
}
//find by reference number
    public Optional<Transaction> findReferenceNumber(String referenceNumber){
        if(referenceNumber == null|| referenceNumber.isBlank()){
            throw new IllegalArgumentException("reference number cannot found");
        }
        for(Transaction transaction : transactions.values()){

            if(transaction.getReferenceNumber().equalsIgnoreCase(referenceNumber)){
                return Optional.of(transaction);
            }
        }
        return Optional.empty();
    }
    //find by accountNum
    public List<Transaction> findByAccountNum(String accountNum) {

        if (accountNum == null || accountNum.isBlank()) {
            throw new IllegalArgumentException("Account number cannot be empty");
        }

        List<Transaction> history = new ArrayList<>();

        for (Transaction transaction : transactions.values()) {

            if (accountNum.equals(transaction.getAccountNum())
                    || accountNum.equals(transaction.getRelatedAccountNum())) {

                history.add(transaction);
            }
        }

        return history;
    }

    public List<Transaction> findAll() {
        return new ArrayList<>(transactions.values());
    }


    public boolean existsByTransactionId(String transactionId) {

        if (transactionId == null || transactionId.isBlank()) {
            throw new IllegalArgumentException("Transaction ID cannot be empty");
        }

        return transactions.containsKey(transactionId);
    }

}
