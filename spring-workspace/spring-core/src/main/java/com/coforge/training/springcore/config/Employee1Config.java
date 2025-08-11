package com.coforge.training.springcore.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.coforge.training.springcore.model.Address1;
import com.coforge.training.springcore.model.Department;
import com.coforge.training.springcore.model.Employee1;

/**
* Author	:Virendra.1.Kumar
* Date		:Jul 30, 2025
* Time		:11:27:48 AM
* Project	:spring-core
*/

@Configuration
public class Employee1Config {

	@Bean
	public Address1 address1() {
		return new Address1("123 Main Street", "Spring Field");  //return address1 object
	}
	
	@Bean
	public Address1 address2() {
		return new Address1("456 Temple Stree", "Mathura");  //return address2 object
	}
	
	@Bean
	public Department department1() {
		return new Department("Engineering"); //return department1 object
	}
	
	@Bean
	public Department department2() {
		return new Department("Sales"); //return department2 object
	}
	
	@Bean
	public Employee1 employee1() {
		return new Employee1(101, "Jhon Doe", address1(), department1()); //return employee1 object
	}
	
	@Bean
	public Employee1 employee2() {
		return new Employee1(102, "Ram Kumar", address1(), department1()); //return employee2 object
	}
}
