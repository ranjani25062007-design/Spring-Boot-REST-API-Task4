package com.cogniva.spring_boot_rest_api.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.cogniva.spring_boot_rest_api.dto.CustomerRequest;
import com.cogniva.spring_boot_rest_api.entity.Customer;
import com.cogniva.spring_boot_rest_api.exception.DuplicateResourceException;
import com.cogniva.spring_boot_rest_api.exception.ResourceNotFoundException;
import com.cogniva.spring_boot_rest_api.repository.CustomerRepository;

@Service
@Transactional
public class CustomerService {
    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) { this.customerRepository = customerRepository; }

    @Transactional(readOnly = true)
    public List<Customer> getAll() { return customerRepository.findAll(); }

    @Transactional(readOnly = true)
    public Customer getById(Long id) {
        return customerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with id: " + id));
    }

    public Customer create(CustomerRequest request) {
        if (customerRepository.findByEmailAddress(request.email()).isPresent())
            throw new DuplicateResourceException("A customer with this email already exists");
        return customerRepository.save(new Customer(request.name(), request.email()));
    }

    public Customer update(Long id, CustomerRequest request) {
        Customer customer = getById(id);
        customerRepository.findByEmailAddress(request.email()).ifPresent(existing -> {
            if (!existing.getId().equals(id)) throw new DuplicateResourceException("A customer with this email already exists");
        });
        customer.setName(request.name());
        customer.setEmail(request.email());
        return customerRepository.save(customer);
    }

    public void delete(Long id) {
        Customer customer = getById(id);
        customerRepository.delete(customer);
    }
}
