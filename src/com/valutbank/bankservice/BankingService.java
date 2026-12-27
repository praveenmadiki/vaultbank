package com.valutbank.bankservice;

import com.valutbank.account.AccountService;
import com.valutbank.account.AccountStatus;
import com.valutbank.account.BankAccount;

import java.math.BigDecimal;
import java.util.Objects;

public class BankingService {
        private final AccountService accountService ;
        //dependency injection here
        public BankingService(AccountService accountService){
            this.accountService= Objects.requireNonNull(accountService,"Account service cannot be null");

        }

        // get balance method
        public BigDecimal checkBalance(String accountNum){
            //validating
            if(accountNum == null|| accountNum.isBlank()){
                throw new IllegalArgumentException("account number cannot be empty");
            }
            //object creation and getting the required account data
            BankAccount account = accountService.getAccountByAccountNum(accountNum);
            //active or not
            if(account.getAccStatus() != AccountStatus.ACTIVE){
                throw new IllegalArgumentException("Account is not active");
            }
            return account.getBalance();

        }

        //deposit money
    public void deposit(String accountNum,BigDecimal amount){
            //validation
            if(accountNum == null||  accountNum.isBlank()){
                throw new IllegalArgumentException("account number cannot be empty");

            }
            //validating amount
            if(amount == null ||  amount.compareTo(BigDecimal.ZERO)<=0){
                throw new IllegalArgumentException(" amount cannot be less than zero ");


            }
            BankAccount account = accountService.getAccountByAccountNum(accountNum);

            if(account.getAccStatus() != AccountStatus.ACTIVE){
                throw new IllegalArgumentException("Account is inactive");
            }

            account.addAmount(amount);
    }
    // withdraw money
    public void withdraw(String accountNum,BigDecimal amount){
        //validation
        if(accountNum == null||  accountNum.isBlank()){
            throw new IllegalArgumentException("account number cannot be empty");

        }
        //validating amount
        if(amount == null ||  amount.compareTo(BigDecimal.ZERO)<=0){
            throw new IllegalArgumentException(" amount cannot be less than zero ");


        }
        BankAccount account = accountService.getAccountByAccountNum(accountNum);

        if(account.getAccStatus() != AccountStatus.ACTIVE){
            throw new IllegalArgumentException("Account is inactive");
        }

         if(account.getBalance().compareTo(amount)<0){
             throw new IllegalArgumentException("insufficient balance");
         }

         account.deductAmount(amount);


    }

    //transfer money
    public void transfer(
            String fromAccountNum,
            String toAccountNum,
            BigDecimal amount
    ) {
        // 1. Validate account numbers
        if (fromAccountNum == null || fromAccountNum.isBlank()) {
            throw new IllegalArgumentException("Source account number is required");
        }

        if (toAccountNum == null || toAccountNum.isBlank()) {
            throw new IllegalArgumentException("Destination account number is required");
        }

        // 4. Retrieve both accounts
        BankAccount sourceAccount =
                accountService.getAccountByAccountNum(fromAccountNum);

        BankAccount destinationAccount =
                accountService.getAccountByAccountNum(toAccountNum);

        sourceAccount.transferTo(destinationAccount, amount);
    }



}
