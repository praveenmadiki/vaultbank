package com.valutbank.customer;


import java.util.Map;
import java.util.HashMap;

public class CustomerRepository {

    private final Map<String, Customer> customers = new HashMap<>();
// saving the customer data
    public void save(Customer customer){
        customers.put(customer.getCustomerId(),customer);
        System.out.println("successfully user data saved  ");
    }
//finding by customer Id
public Customer findById(String customerId) {

    Customer customer = customers.get(customerId);

    if (customer == null) {
        throw new IllegalArgumentException("Customer not found!");
    }

    return customer;
}
    // finding by emailId
    public Customer findByEmailId(String email) {

        for (Customer customer : customers.values()) {

            if (customer.getEmail().equalsIgnoreCase(email)) {
                return customer;
            }
        }

        return null;
    }

}
