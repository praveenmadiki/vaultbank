package com.valutbank.transaction.model;

import com.valutbank.transaction.enums.TransactionChannel;
import com.valutbank.transaction.enums.TransactionStatus;
import com.valutbank.transaction.enums.TransactionType;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;

public class Transaction {

    private final String transactionId ;
    private final String accountNum;
    private final String referenceNumber;
    private final String relatedAccountNum;
    private final TransactionType transactionType;
    private final BigDecimal amount;
    private  TransactionStatus status;
    private final TransactionChannel channel;
    private final String description ;
    private final LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private LocalDateTime completedAt;

    public Transaction(
            String transactionId,
            String referenceNumber,
            String accountNum,
            String relatedAccountNum,
            TransactionType transactionType,
            BigDecimal amount,
            TransactionChannel channel,
            String description
    ) {

        // Mandatory field validation
        if (transactionId == null || transactionId.isBlank()) {
            throw new IllegalArgumentException("Transaction ID is required");
        }

        if (referenceNumber == null || referenceNumber.isBlank()) {
            throw new IllegalArgumentException("Reference number is required");
        }

        if (accountNum == null || accountNum.isBlank()) {
            throw new IllegalArgumentException("Account number is required");
        }

        if (transactionType == null) {
            throw new IllegalArgumentException("Transaction type is required");
        }

        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Transaction amount must be positive");
        }

        if (channel == null) {
            throw new IllegalArgumentException("Transaction channel is required");
        }

        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("Description is required");
        }
        validateAccountCombination(
                accountNum,
                relatedAccountNum,
                transactionType
        );

        // Initialize immutable fields
        this.transactionId = transactionId;
        this.referenceNumber = referenceNumber;
        this.accountNum = accountNum;
        this.relatedAccountNum = relatedAccountNum;
        this.transactionType = transactionType;
        this.amount = amount;
        this.channel = channel;
        this.description = description;

        // Initialize transaction lifecycle
        this.status = TransactionStatus.INITIATED;

        this.createdAt = LocalDateTime.now();
        this.updatedAt = this.createdAt;
        this.completedAt = null;
    }

    public void validateAccountCombination(String accountNum,String relatedAccountNum,TransactionType transactionType){

        switch (transactionType){
            case DEPOSIT :
            case WITHDRAWAL:
                if(relatedAccountNum!=null){
                    throw new IllegalArgumentException("Related account is not allowed for this transaction ");
                }break;
            case TRANSFER:
                if(relatedAccountNum==null || relatedAccountNum.isBlank()){
                    throw new IllegalArgumentException("destination cannot be empty");
                }
                if(accountNum.equals(relatedAccountNum)){
                    throw new IllegalArgumentException("Source and destination account must be different ");
                }

                 }


}

    public String getTransactionId() {
        return transactionId;
    }

    public String getAccountNum() {
        return accountNum;
    }

    public String getReferenceNumber() {
        return referenceNumber;
    }

    public String getRelatedAccountNum() {
        return relatedAccountNum;
    }

    public TransactionType getTransactionType() {
        return transactionType;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public TransactionStatus getStatus() {
        return status;
    }

    public TransactionChannel getChannel() {
        return channel;
    }

    public String getDescription() {
        return description;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public LocalDateTime getCompletedAt() {
        return completedAt;
    }


    public void updateStatus(TransactionStatus newStatus){
        if(newStatus == null){
 throw new IllegalArgumentException("Transaction status cannot be null");
}
        boolean validTransaction = switch(this.status){
            case INITIATED ->
                newStatus == TransactionStatus.SUCCESS || newStatus == TransactionStatus.FAILED;
            case
                    SUCCESS ->
                newStatus == TransactionStatus.REVERSED;
            case FAILED ,REVERSED -> false;
        };

        if(!validTransaction){
            throw new IllegalArgumentException("Invalid transaction status transition:"+status+"->"+newStatus);
        }
        this.status=newStatus;
        this.updatedAt=LocalDateTime.now();
        if(newStatus==TransactionStatus.SUCCESS
                || newStatus == TransactionStatus.FAILED
                || newStatus == TransactionStatus.REVERSED){
            this.completedAt = this.updatedAt;
        }



}
    // equals()
    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        Transaction that = (Transaction) obj;

        return transactionId.equals(that.transactionId);
    }


    // hashCode()
    @Override
    public int hashCode() {
        return Objects.hash(transactionId);
    }


    // toString()
    @Override
    public String toString() {

        return "Transaction{" +
                "transactionId='" + transactionId + '\'' +
                ", referenceNumber='" + referenceNumber + '\'' +
                ", accountNum='" + accountNum + '\'' +
                ", relatedAccountNum='" + relatedAccountNum + '\'' +
                ", transactionType=" + transactionType +
                ", amount=" + amount +
                ", status=" + status +
                ", channel=" + channel +
                ", createdAt=" + createdAt +
                '}';
    }

}
