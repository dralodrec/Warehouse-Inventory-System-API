
package com.warehouse.api.service;

import com.warehouse.api.dto.CustomerRequest;
import com.warehouse.api.entity.Customer;
import com.warehouse.api.repository.CustomerRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    public Customer createCustomer(CustomerRequest request) {

        Customer customer = new Customer(
                request.name().trim(),
                request.email().trim()
        );

        return customerRepository.save(customer);
    }
}
