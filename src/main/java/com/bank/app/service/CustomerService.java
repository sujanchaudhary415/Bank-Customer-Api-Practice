package com.bank.app.service;

import com.bank.app.model.Customer;

import java.util.List;

public interface CustomerService {

    Customer createCustomer(Customer customer);
    List<Customer> getAllCustomers();
    Customer getCustomerByID(Long id);
    String deleteCustomerById(Long id);
    String updateCustomerById(Customer customer,Long id);
}
