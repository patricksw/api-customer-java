package com.customer.api.service;

import com.customer.api.model.Customer;
import com.customer.api.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {
    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public List<Customer> findAll() {
        return customerRepository.findAll();
    }

    public Customer findById(Long id) {
        return customerRepository.findById(id).orElse(null);
    }

    public Customer create(Customer customer) {
        return customerRepository.save(customer);
    }

    public Customer update(Long id, Customer c) {
        Customer found = customerRepository.findById(id).orElse(null);
        if (found == null) {
            return null;
        }
        found.setName(c.getName());
        found.setEmail(c.getEmail());
        return customerRepository.save(found);
    }

    public void delete(Long id) {
        customerRepository.deleteById(id);
    }
}
