package com.coforge.training.springcore.model;

/**
* Author	:Virendra.1.Kumar
* Date		:Jul 30, 2025
* Time		:11:15:51 AM
* Project	:spring-core
*/

/*
 * Example of using Spring Core Dependency Injection (DI) with an Employee1 class. 
 * This example will demonstrate how to inject dependencies into the Employee1 class, 
 * such as a Department and an Address1 using Java Configuration.
 */
public class Department {

	private String name;

	public Department(String name) {
		super();
		this.name = name;
	}

	@Override
	public String toString() {
		return "Department [name=" + name + "]";
	}
	
	
}
