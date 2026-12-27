package com.valutbank.account;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;

public class AccountRepository {

    private final HashMap<String,BankAccount> accounts = new HashMap<>();

    public void save(BankAccount account) {

        if (account == null) {
            throw new IllegalArgumentException("Account cannot be null");
        }

        String accountNum = account.getAccountNum();

        if (accounts.containsKey(accountNum)) {
            throw new IllegalArgumentException("Account number already exists");
        }

        accounts.put(accountNum, account);
    }
    public BankAccount findByAccId(String accountNum){
        if (accountNum == null || accountNum.isBlank()) {
            throw new IllegalArgumentException(
                    "Account number cannot be empty");
        }
        BankAccount account =accounts.get(accountNum);
        if(account == null ){

            throw new IllegalArgumentException("account not found");

        }
        return account;
    }
    public List<BankAccount> findByCusId(String customerId){
        if (customerId == null || customerId.isBlank()) {
            throw new IllegalArgumentException(
                    "Customer ID cannot be empty");
        }
        List<BankAccount> customerAccounts = new ArrayList<>();
        for(BankAccount account : accounts.values()){


            if(account.getCustomerId().equalsIgnoreCase(customerId)){
                customerAccounts.add(account);
            }
        }
        return customerAccounts;
    }
    public boolean exitsByAccountNum(String accountNum)
    {
        if (accountNum == null || accountNum.isBlank()) {
            return false;
        }

        return accounts.containsKey(accountNum);
    }
    public List<BankAccount> findAll() {

        return new ArrayList<>(accounts.values());
    }

    public boolean existsByAccountNum(String accountNum) {
        return accounts.containsKey(accountNum);
    }
}