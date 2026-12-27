package com.valutbank.account;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;

public class BankAccount {

    private final String accountNum;
    private final String customerId;
    private final AccountType accountType ;
    private  AccountStatus accStatus;
    private final LocalDateTime createdAt;
    private  LocalDateTime updatedAt;
    private  BigDecimal balance;

    public BankAccount(
            String customerId,
            String accountNum,
            AccountType accountType
    ){
        if(customerId==null || customerId.isBlank()){
            throw new IllegalArgumentException("customer Id cannot be empty");
        }
        if (accountNum==null|| accountNum.isBlank()){
            throw new IllegalArgumentException("Account number cannot be empty");

        }
        if(accountType==null){
            throw new IllegalArgumentException("Account type cannot be null");

        }
        this.accountNum=accountNum;
        this.customerId=customerId;
        this.accountType=accountType;
        this.accStatus=AccountStatus.ACTIVE;
        this.balance=BigDecimal.ZERO;
        this.createdAt= LocalDateTime.now();
        this.updatedAt=LocalDateTime.now();


    }


    public String getAccountNum() {
        return accountNum;
    }

    public String getCustomerId() {
        return customerId;
    }

    public AccountType getAccountType() {
        return accountType;
    }

    public AccountStatus getAccStatus() {
        return accStatus;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    /*public void updateBalance(BigDecimal amount){
        if(amount==null|| amount.compareTo(BigDecimal.ZERO)<0){
            throw new IllegalArgumentException("Invalid balance amount ");

        }
        this.balance= amount;
        updateTimeStamp();

    }*/
    public void addAmount(BigDecimal amount){
        if(amount==null|| amount.compareTo(BigDecimal.ZERO)<=0){
            throw new IllegalArgumentException("Invalid balance amount ");

        }
        this.balance =this.balance.add(amount);
        updateTimeStamp();
    }
    public void deductAmount(BigDecimal amount){
        if(amount==null|| amount.compareTo(BigDecimal.ZERO)<=0){
            throw new IllegalArgumentException("Invalid balance amount ");

        }
        if (this.balance.compareTo(amount) < 0) {
            throw new IllegalStateException("Insufficient balance");
        }
        this.balance =this.balance.subtract(amount);
        updateTimeStamp();
    }

    // tranfering amount
    public void transferTo(BankAccount destinationAccount,BigDecimal amount){
        if(destinationAccount == null ){
            throw new IllegalArgumentException("destination account cannot be null");

        }
        if (this.equals(destinationAccount)) {
            throw new IllegalArgumentException("Cannot transfer to the same account");
        }
        if(destinationAccount.getAccStatus()!= AccountStatus.ACTIVE || this.getAccStatus() != AccountStatus.ACTIVE){
            throw new IllegalStateException("Both accounts must be active");
            
        }
        if (amount==null|| amount.compareTo(BigDecimal.ZERO)<=0){
            throw new IllegalArgumentException("Invalid balance amount ");
        }
        if(this.balance.compareTo(amount) <0) {
            throw new IllegalStateException("Insufficient balance");
        }
        BigDecimal newSourceBalance = this.balance.subtract(amount);
        BigDecimal newDestinationBalance = destinationAccount.getBalance().add(amount);

        this.balance = newSourceBalance;
        destinationAccount.balance = newDestinationBalance;
        updateTimeStamp();
        destinationAccount.updateTimeStamp();


    }
    public void updateAccountStatus(AccountStatus status){
        if(status == null){
            throw new IllegalArgumentException("Account status not be null");

        }
        if(this.accStatus == AccountStatus.CLOSED){
            throw new IllegalArgumentException("closed cannot be modified");
        }
        this.accStatus=status;
        updateTimeStamp();
    }
    public void updateTimeStamp(){
        this.updatedAt=LocalDateTime.now();

    }
    @Override
    public String toString() {
        return "BankAccount{" +
                "accountNum='" + accountNum + '\'' +
                ", customerId='" + customerId + '\'' +
                ", accountType=" + accountType +
                ", accStatus=" + accStatus +
                ", balance=" + balance +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                '}';
    }

    @Override
    public boolean equals(Object obj){
        if(this == obj ) return true;
        if(!(obj instanceof BankAccount)) return false;


        BankAccount other = (BankAccount) obj;
        return accountNum.equals(other.accountNum);

    }
    @Override
    public int hashCode(){
        return Objects.hash(accountNum);
    }
}
