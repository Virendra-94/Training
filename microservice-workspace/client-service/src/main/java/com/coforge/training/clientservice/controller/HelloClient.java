package com.coforge.training.clientservice.controller;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import com.coforge.training.helloservice.model.Employee;

/**
* Author	:Virendra.1.Kumar
* Date 		:Aug 6, 2025
* Time		:12:09:45 PM
* Project	: client-service
*/

@FeignClient(name = "hello-service")
public interface HelloClient {

	@GetMapping("/hello")
	String getHello();
	
	@GetMapping("/viren")
	String getMessage();
	
	@GetMapping("/employees")
	List<Employee> getEmployees();
	
}
