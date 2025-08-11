package com.coforge.training.clientservice.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.coforge.training.helloservice.model.Employee;

/**
 * Author	:Virendra.1.Kumar
 * Date 		:Aug 6, 2025
 * Time		:12:13:31 PM
 * Project	: client-service
 */

@RestController
public class HelloWorldConsumerController {

	//Instance of feign
	private final HelloClient helloClient;

	//DI Using Constructor
	public HelloWorldConsumerController(HelloClient helloClient) {
		super();
		this.helloClient = helloClient;
	}

	//Open Postman/Browser - http://localhost:8091/get-hello
	@GetMapping("/get-hello")
	public String getMethodName() {
		return helloClient.getHello();
	}

	//Open Postman/Browser - http://localhost:8091/get-hello
	@GetMapping("/get-demo")
	public String getDemoName() {
		return helloClient.getMessage();
	}

	//Open Postman/Browser - http://localhost:8091/get-employees
	@GetMapping("/get-employees")
	public List<Employee> getEmployee() {
		return helloClient.getEmployees();
	}
}
