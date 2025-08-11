package com.coforge.training.springcore;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.coforge.training.springcore.model.Book;

/**
* Author	:Virendra.1.Kumar
* Date		:Jul 29, 2025
* Time		:3:06:22 PM
* Project	:spring-core
*/

public class BookApp {

	/* Central Interface to provide configuration for Spring Application.
    It is responsible for instantiating, wiring,configuring & managing life cycle of Objects
     Implements Spring IOC */
	public static void main(String[] args) {
		
		ApplicationContext context = new ClassPathXmlApplicationContext("BookConfig.xml");
		
		 //Get the Employee Bean/Object from xml file
		Book b1 = (Book) context.getBean("book1");
		b1.display();
		
		Book b2 = (Book) context.getBean("book2");
		b2.display();
		
		Book b3 = (Book) context.getBean("book3");
		b3.display();
		
		Book b4 = (Book) context.getBean("book4"); 
		b4.display();
		
		((ClassPathXmlApplicationContext) context).close();
	}
}
