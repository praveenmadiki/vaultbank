package com.valutbank.transaction.processor;

import com.valutbank.transaction.model.Transaction;

public interface TransactionProcessor {
    void process(Transaction transaction);
}
