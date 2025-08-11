package com.coforge.training.helloworld.controller;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.coforge.training.helloworld.model.Employee;

/**
* Author	:Virendra.1.Kumar
* Date		:Jul 31, 2025
* Time		:2:48:22 PM
* Project	:hello-world
*/

@RestController
public class HelloWorldController {

	//open Browser -- http://localhost:8080/myweb/
	@GetMapping("/")
	public String sayHello() {
		return "Hello World from Spring Boot!😊😂🤣";
	}
	
	//open Browser -- http://localhost:8080/myweb/test
	@GetMapping("/test")
	public String getTest() {
		return "She Sells Sea Shells in the Sea.🙌🙌";
	}
	
	//open Browser -- http://localhost:8080/myweb/hello
	@GetMapping("/hello")
	public Collection<String>sayHello1() {
		return IntStream.range(0, 10)
				.mapToObj(i -> "Hello number " + i)
				.collect(Collectors.toList());
	}
	
	@GetMapping("/employees")
	public List<Employee> getEmployees(){
		
		Employee e1 = new Employee(101, "James", "Gsoling", "james@sun.com");
		Employee e2 = new Employee(102, "Rod", "Jhonson", "rod@spring.com");
		Employee e3 = new Employee(103, "Gavin", "King", "king@sun.com");
		
		List<Employee> empList = new ArrayList<>();
		
		empList.add(e1);
		empList.add(e2);
		empList.add(e3);
		
		return empList;
	}
	
}
