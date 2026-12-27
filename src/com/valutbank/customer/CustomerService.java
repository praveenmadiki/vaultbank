package com.valutbank.customer;

import java.time.LocalDate;
import java.time.Period;


public class CustomerService {


    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository repository) {
        this.customerRepository = repository;
    }

    public Customer registerCustomer(String fullName, String email, String mobileNum,
                                     LocalDate dob , String address, Gender gender )
    {
        validateCustomer(fullName,email,mobileNum,dob,address,gender);

        if (customerRepository.findByEmailId(email) != null) {
            throw new IllegalArgumentException("Email already registered!");
        }

        //customerId creation and passing to the customer constructor
         String customerId = createCustomerId();
        Customer customer = new Customer(
                customerId, fullName, email,
                mobileNum, dob, address, gender
        );

        customerRepository.save(customer);

        return customer;



    }
    private void validateCustomer(String fullName, String email, String mobileNum,
                                 LocalDate dob , String address, Gender gender){
        // Full Name

            if (fullName == null || fullName.isBlank()) {
                throw new IllegalArgumentException("Invalid name");
            }


        // Email

            if (email == null || !email.matches("[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}")) {
                throw new IllegalArgumentException("Invalid email");
            }


        // Mobile Number

            if (mobileNum == null || !mobileNum.matches("[0-9]{10}")) {
                throw new IllegalArgumentException("Invalid mobile number");
            }


        // Date of Birth

            if (dob == null|| dob.isAfter(LocalDate.now()) ) {
                throw new IllegalArgumentException("Invalid date of birth");
            }
        int age = Period.between(dob,LocalDate.now()).getYears();

            if ( age< 18) {
                throw new IllegalArgumentException("customer age is bellow 18 , Invalid age limit");
            }




        // Address

            if (address == null || address.isBlank()) {
throw new IllegalArgumentException("Invalid address");
            }


        // Gender

            if (gender == null) {
              throw new IllegalArgumentException("Invalid gender");
            }


        // KYC Status



    }

    public Customer getCustomerById(String customerId){

        if (customerId == null || customerId.isBlank()) {
            throw new IllegalArgumentException("Customer ID cannot be empty");
        }
        return customerRepository.findById(customerId);
    }
    public Customer getCustomerByEmailId(String email){
        return customerRepository.findByEmailId(email);
    }
    int idNum = 1000;
    public String createCustomerId(){

         idNum++;

        return "cus"+idNum ;


    }

}