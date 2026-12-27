package com.valutbank.transaction.service;
import java.util.concurrent.atomic.AtomicLong;
public class TransactionIdGenerator
{
        private final AtomicLong transactionCounter = new AtomicLong(1000);
        public String generateTransactionId(){

        long id = transactionCounter.incrementAndGet();
        return "TXN"+id;}

        private final AtomicLong referenceCounter = new AtomicLong(5000);
        public String generateReferenceId(){
            long refId = referenceCounter.incrementAndGet();
            return "VBREF"+refId;
        }



}
