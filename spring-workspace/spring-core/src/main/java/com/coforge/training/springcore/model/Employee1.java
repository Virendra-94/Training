package com.coforge.training.springcore.model;

/**
* Author	:Virendra.1.Kumar
* Date		:Jul 30, 2025
* Time		:11:21:36 AM
* Project	:spring-core
*/

public class Employee1 {

	private int empId;
	private String name;
	private Address1 address;
	private Department department;
	
	public Employee1(int empId, String name, Address1 address, Department department) {
		super();
		this.empId = empId;
		this.name = name;
		this.address = address;
		this.department = department;
	}
	
	public void displayEmployee() {
		System.out.println("Employee Id   	: "+empId);
		System.out.println("Employee Name   : "+name);
		System.out.println("Addres   		: "+address);
		System.out.println("Department   	: "+department);
	}
}
