package com.coforge.training.customerfiledemo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.coforge.training.customerfiledemo.model.Customer;
import com.coforge.training.customerfiledemo.repository.CustomerRepository;

/**
 * Author	:Virendra.1.Kumar
 * Date		:Aug 5, 2025
 * Time		:12:22:44 PM
 * Project	:customer-filedemo
 */

@Service

public class CustomerService {

	//To call the methods of customerRepository from here
	private final CustomerRepository customerRepository;
	//generate customer - DI
	public CustomerService(CustomerRepository customerRepository) {
		this.customerRepository = customerRepository;
	}
	public Customer saveCustomer(Customer customer) {
		return customerRepository.save(customer);
	}
	public Optional<Customer> getCustomerById(Long customerId) {
		return customerRepository.findById(customerId);
	}
	public List<Customer> getAllCustomers() {
		return customerRepository.findAll();
	}
}


