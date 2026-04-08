package com.bank.app.controller;

import com.bank.app.model.Customer;

import com.bank.app.service.CustomerServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
public class CustomerController {

    @Autowired
    CustomerServiceImpl customerService;

    @PostMapping("/api/customers")
    public ResponseEntity<Customer> createCustomer(@RequestBody Customer customer)
    {
        Customer savedCustomer= customerService.createCustomer(customer);
        return new ResponseEntity<>(savedCustomer, HttpStatus.CREATED);
    }

    @GetMapping("/api/customers")
    public ResponseEntity<List<Customer>> getAllCustomers()
    {
        List<Customer>customers=customerService.getAllCustomers();
        return new ResponseEntity<>(customers,HttpStatus.OK);

    }

    @GetMapping("/api/customers/{id}")
    public Customer getCustomerById(@PathVariable  Long id)
    {
        return customerService.getCustomerByID(id);
    }

    @DeleteMapping("/api/customers/{id}")
    public String deleteCustomerById(@PathVariable  Long id)
    {
        return customerService.deleteCustomerById(id);
    }

    @PutMapping("/api/customers/{id}")
    public String updateCustomerById(@RequestBody Customer customer ,@PathVariable Long id)
    {
        return customerService.updateCustomerById(customer,id);
    }


}
