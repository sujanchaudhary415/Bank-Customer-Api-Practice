package com.bank.app.service;

import com.bank.app.model.Customer;
import com.bank.app.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class CustomerServiceImpl implements CustomerService {
    @Autowired
    CustomerRepository customerRepo;

    @Override
    public Customer createCustomer(Customer customer) {
        return customerRepo.save(customer); // ID will be auto-generated
    }

    @Override
    public List<Customer> getAllCustomers() {
      return  customerRepo.findAll();

    }

    @Override
    public Customer getCustomerByID(Long id) {
        return customerRepo.findById(id)
                .orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND,"Customer Not found"));

    }

    @Override
    public String deleteCustomerById(Long id) {
        Customer customer=customerRepo.findById(id)
                .orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Category Not Found"));
          customerRepo.delete(customer);
          return "Customer with id: "+id+ "deleted Succfully";

    }

    @Override
    public String updateCustomerById(Customer customer,Long id) {
           Customer existingCustomer= customerRepo.findById(id)
                   .orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Category Not Found"));
           existingCustomer.setFirstName(customer.getFirstName());
           existingCustomer.setLastName(customer.getLastName());
           existingCustomer.setEmail(customer.getEmail());
           existingCustomer.setPhoneNumber(customer.getPhoneNumber());
           customerRepo.save(existingCustomer);
           return "Updated";

    }



}
