package com.coforge.training.customerfiledemo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.coforge.training.customerfiledemo.model.Customer;

/**
* Author	:Virendra.1.Kumar
* Date		:Aug 5, 2025
* Time		:12:18:45 PM
* Project	:customer-filedemo
*/

public interface CustomerRepository extends JpaRepository<Customer, Long>{

	
}
