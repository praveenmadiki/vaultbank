package com.valutbank.account;


import com.valutbank.customer.CustomerService;

import java.util.List;
import java.util.Objects;

public class AccountService {

    private final AccountRepository accountRepository;
    private final CustomerService customerService;

    public AccountService(AccountRepository accountRepository,CustomerService customerService){
        this.accountRepository = Objects.requireNonNull(accountRepository,"account repo cannot be empty")  ;
        this.customerService= Objects.requireNonNull(customerService,"customer object cannot be empty");

    }
    public BankAccount createAccount(String customerId,AccountType accountType){
        if (customerId == null || customerId.isBlank()) {
            throw new IllegalArgumentException("Customer ID cannot be empty");
        }

        if (accountType == null) {
            throw new IllegalArgumentException("Account type cannot be null");
        }
        customerService.getCustomerById(customerId);

           String accountNum= generateAccountNumber( customerId,accountType);



            BankAccount account= new BankAccount(customerId,accountNum,accountType);
            accountRepository.save(account);
            return account;



    }
    private int savings =1000;
    private int current = 1000;

    private String generateAccountNumber(String customerId, AccountType accountType){
        String accountNum;


        if (accountType == AccountType.SAVINGS){
            do{
                savings++;
                accountNum= "VB"+customerId+"S"+savings;
            }while (accountRepository.existsByAccountNum(accountNum));


        }
        else if(accountType == AccountType.CURRENT) {

            do{
                current++;
                accountNum = "VB" + customerId + "C" + current;
            }while(accountRepository.existsByAccountNum(accountNum));
        }
        else throw new IllegalArgumentException("Unsupported account type");
        return accountNum;
    }



    public BankAccount getAccountByAccountNum(String accountNum){
        if (accountNum == null || accountNum.isBlank()) {
            throw new IllegalArgumentException("Account number cannot be empty");
        }
        return accountRepository.findByAccId(accountNum);
    }



    public List<BankAccount> getAccountByCustomerId(String customerId){
        if (customerId == null || customerId.isBlank()) {
            throw new IllegalArgumentException("Customer ID cannot be empty");
        }
        return accountRepository.findByCusId(customerId
        );
    }


    public List<BankAccount> getAllAccounts(){
        return accountRepository.findAll();
    }

}

