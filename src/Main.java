import com.valutbank.bankservice.BankingService;
import com.valutbank.customer.*;
import com.valutbank.account.*;
import com.valutbank.transaction.enums.TransactionChannel;
import com.valutbank.transaction.enums.TransactionType;
import com.valutbank.transaction.model.Transaction;
import com.valutbank.transaction.processor.DepositProcessor;
import com.valutbank.transaction.processor.TransferProcessor;
import com.valutbank.transaction.processor.WithdrawalProcessor;
import com.valutbank.transaction.repository.TransactionRepository;
import com.valutbank.transaction.service.TransactionIdGenerator;
import com.valutbank.transaction.service.TransactionService;

import java.time.LocalDate;
import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;


public class Main {

    public static void main(String[] args) {
        System.out.println("================================");
        System.out.println("       WELCOME TO VAULTBANK");
        System.out.println("================================");
        Scanner sc = new Scanner(System.in);
        CustomerRepository customerRepository = new CustomerRepository();
        AccountRepository accountRepository= new AccountRepository();


        CustomerService customerService = new CustomerService(customerRepository);
        AccountService accountService = new AccountService(accountRepository,customerService);
        BankingService bankingService = new BankingService(accountService);

        //transaction processor
        DepositProcessor depositProcessor = new DepositProcessor(bankingService);
        WithdrawalProcessor withdrawalProcessor = new WithdrawalProcessor(bankingService);
        TransferProcessor transferProcessor = new TransferProcessor(bankingService);
        TransactionRepository transactionRepository = new TransactionRepository();
        TransactionIdGenerator transactionIdGenerator = new TransactionIdGenerator();

        TransactionService transactionService = new TransactionService(transactionRepository,transactionIdGenerator,depositProcessor,withdrawalProcessor,transferProcessor);
        int choice;
        do{
            System.out.println("================================");
            System.out.println("              Menu              ");
            System.out.println("================================");
            System.out.println("1.Register Customer");
            System.out.println("2.Create Bank Account ");
            System.out.println("3.Deposit Money");
            System.out.println("4.Withdraw Money");
            System.out.println("5.Check Balance");
            System.out.println("6.Tranfer Money");
            System.out.println("7. View Account Transaction History");
            System.out.println("8. View All Transactions (Admin)");
            System.out.println("9.Exit");
            System.out.println("enter your choice :");
            choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {

                case 1:
                    System.out.println(" Register Customer selected");


                    try {
                        System.out.println("enter your full name :");
                        String name = sc.nextLine();

                        System.out.println("enter your Email:");
                        String email = sc.nextLine();

                        System.out.println("enter your date of birth (YYYY-MM-DD):");
                        LocalDate dob= LocalDate.parse(sc.nextLine());

                        System.out.println("enter your mobile number :");
                        String mobileNum=sc.nextLine();

                        System.out.println("enter your address:");
                        String address=sc.nextLine();

                        System.out.println("enter your gender might be in MALE/FEMALE/OTHER:");
                        Gender gender = Gender.valueOf(
                                sc.nextLine().trim().toUpperCase());

                        Customer customer = customerService.registerCustomer(name,email,mobileNum,dob,address,gender);
                        //printing register user data

                        System.out.println("\nRegistration Successful!");
                        System.out.println("Customer ID: " + customer.getCustomerId());
                        System.out.println("Name: " + customer.getFullName());
                        System.out.println("Email: " + customer.getEmail());
                        System.out.println("KYC Status: " + customer.getKycStatus());



                    } catch (Exception e) {
                        System.out.println("Registration Failed: " + e.getMessage());
                    }
                    break;


                case 2:
                    System.out.println("Create Bank Account selected");
                    try{
                        System.out.println("Enter your Customer Id:");
                        String customerId= sc.nextLine();
                        System.out.println("Enter your account type :\n1.SAVINGS\n2.CURRENT:");
                        AccountType accountType = AccountType.valueOf(sc.nextLine().trim().toUpperCase());
                        BankAccount account= accountService.createAccount(customerId,accountType);

                        System.out.println(accountType+" created successfully ");

                        System.out.println("Account details: ");
                        System.out.println("\nAccount Number : " + account.getAccountNum());
                        System.out.println("Customer ID    : " + account.getCustomerId());
                        System.out.println("Account Type   : " + account.getAccountType());
                        System.out.println("Account Status : " + account.getAccStatus());
                        System.out.println("Balance        : " + account.getBalance());
                        System.out.println("Created At     : " + account.getCreatedAt());


                    }catch (Exception e){
                        System.out.println("creation account faild :"+e.getMessage());
                    }
                    break;


                case 3: {
                    try{
                        System.out.println("----- DEPOSIT MONEY -----");


                    System.out.print("Enter account number: ");
                    String accountNum = sc.nextLine();

                    System.out.print("Enter deposit amount: ");
                    BigDecimal amount = new BigDecimal(sc.nextLine());

                    TransactionChannel channel = readChannel(sc);

                        System.out.print("Enter Description: ");
                        String description = sc.nextLine().trim();

                       Transaction transaction = transactionService.processTransaction(accountNum,null, TransactionType.DEPOSIT
                        ,amount,channel,description);
                        //bankingService.deposit(accountNum, amount);
                        System.out.println("Deposit successful!");
                        System.out.println(transaction);
                    } catch (IllegalArgumentException | IllegalStateException e) {
                        System.out.println("Deposit failed: " + e.getMessage());
                    }

                    break;
                }

                case 4: {
                    try{
                    System.out.println("----- WITHDRAW MONEY -----");

                    System.out.print("Enter account number: ");
                    String accountNum = sc.nextLine();

                    System.out.print("Enter withdrawal amount: ");
                    BigDecimal amount = new BigDecimal(sc.nextLine().trim());

                    TransactionChannel channel= readChannel(sc);
                        System.out.print("Enter Description: ");
                        String description = sc.nextLine().trim();

                        Transaction transaction = transactionService.processTransaction(
                                accountNum,
                                null,
                                TransactionType.WITHDRAWAL,
                                amount,
                                channel,
                                description
                        );

                        System.out.println("\nWithdrawal Successful!");
                        System.out.println(transaction);

                    } catch (RuntimeException e) {
                        System.out.println("Withdrawal failed :"+e.getMessage());
                    }

                    break;
                }

                case 5: {
                    System.out.println("----- CHECK BALANCE -----");

                    System.out.print("Enter account number: ");
                    String accountNum = sc.nextLine();

                    try {
                        BigDecimal balance = bankingService.checkBalance(accountNum);
                        System.out.println("Available Balance: ₹" + balance);
                    } catch (IllegalArgumentException | IllegalStateException e) {
                        System.out.println("Unable to check balance: " + e.getMessage());
                    }

                    break;
                }

                case 6: {
                    try{

                    System.out.println("----- TRANSFER MONEY -----");

                    System.out.print("Enter source account number: ");
                    String fromAccountNum = sc.nextLine().trim();

                    System.out.print("Enter destination account number: ");
                    String toAccountNum = sc.nextLine().trim();



                    System.out.print("Enter transfer amount: ");
                    BigDecimal amount = new BigDecimal(sc.nextLine().trim());

                    TransactionChannel channel = readChannel(sc);
                        System.out.print("Enter Description: ");
                        String description = sc.nextLine().trim();
                        Transaction transaction = transactionService.processTransaction(
                                fromAccountNum,
                                toAccountNum,
                                TransactionType.TRANSFER,
                                amount,
                                channel,
                                description
                        );

                        System.out.println("\nTransfer Successful!");
                        System.out.println(transaction);


                    } catch (IllegalArgumentException | IllegalStateException e) {
                        System.out.println("Transfer failed: " + e.getMessage());
                    }

                    break;
                }


                case 7: {
                    System.out.print("Enter Account Number: ");
                    String accountNum = sc.nextLine().trim();

                    try {
                        List<Transaction> history =
                                transactionService.getAccountHistory(accountNum);

                        System.out.println("\n========== TRANSACTION HISTORY ==========");

                        if (history.isEmpty()) {
                            System.out.println("No transactions found.");
                        } else {
                            for (Transaction transaction : history) {
                                System.out.println(transaction);
                                System.out.println("-----------------------------------------");
                            }
                        }

                    } catch (IllegalArgumentException e) {
                        System.out.println("Error: " + e.getMessage());
                    }

                    break;
                }

                case 8: {
                    List<Transaction> transactions =
                            transactionService.getAllTransactions();

                    System.out.println("\n========== ALL TRANSACTIONS ==========");

                    if (transactions.isEmpty()) {
                        System.out.println("No transactions available.");
                    } else {
                        for (Transaction transaction : transactions) {
                            System.out.println(transaction);
                            System.out.println("-------------------------------------");
                        }
                    }

                    break;
                }


                case 9:
                    System.out.println("Thank you for using VaultBank!");
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }




        }while( choice != 9 );





    }

    public static TransactionChannel readChannel(Scanner sc){
        System.out.println("\nSelect Transaction Channel:");
        System.out.println("1. Branch");
        System.out.println("2. ATM");
        System.out.println("3. Online");
        System.out.println("4. Mobile Banking");

        System.out.println("choose channel:");
        int choice = Integer.parseInt(sc.nextLine().trim());
        return switch(choice){
            case 1-> TransactionChannel.BRANCH;
            case 2 -> TransactionChannel.ATM;
            case 3-> TransactionChannel.ONLINE;
            case 4-> TransactionChannel.MOBILE_BANKING;
            default -> throw new IllegalArgumentException("Invalid transaction channel");
    };
}}

