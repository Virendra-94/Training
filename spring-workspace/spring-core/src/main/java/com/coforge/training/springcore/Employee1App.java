package com.coforge.training.springcore;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.coforge.training.springcore.config.Employee1Config;
import com.coforge.training.springcore.config.ProductConfig;
import com.coforge.training.springcore.model.Employee;
import com.coforge.training.springcore.model.Employee1;

/**
* Author	:Virendra.1.Kumar
* Date		:Jul 30, 2025
* Time		:11:36:15 AM
* Project	:spring-core
*/

public class Employee1App {

	public static void main(String[] args) {
		
		ApplicationContext context = new AnnotationConfigApplicationContext(Employee1Config.class);
		
		Employee1 emp1 = (Employee1)context.getBean("employee1", Employee1.class);
		emp1.displayEmployee();
		
		System.out.println();

		Employee1 emp2 = (Employee1)context.getBean("employee2", Employee1.class);
		emp2    .displayEmployee();
		
		((AnnotationConfigApplicationContext) context).close();
	}

}
