package com.coforge.training.helloservice.model;

/**
* Author	:Virendra.1.Kumar
* Date 		:Aug 6, 2025
* Time		:12:41:54 PM
* Project	: hello-service
*/


public class Employee {
	
	private int id;
	private String name;
	private double salary;
	
	public Employee() {
		
	}

	public Employee(int id, String name, double salary) {
		super();
		this.id = id;
		this.name = name;
		this.salary = salary;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}
	
	
}
