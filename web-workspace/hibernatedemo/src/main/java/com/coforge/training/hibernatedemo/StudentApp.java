package com.coforge.training.hibernatedemo;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class StudentApp {

	public static void main(String[] args) {
		
		 //It is used to configure hibernate App
    	Configuration cfg = new Configuration();
    	cfg.configure("hibernate.cfg.xml");
    	
    	// It is a factory of sessions
    	SessionFactory sf = cfg.buildSessionFactory();
    	
    	//Create physical connection with db
    	Session session = sf.openSession();
    	Transaction t = session.beginTransaction();
    	
    	Student s1 = new Student();
    	
    	Scanner s = new Scanner(System.in);
    	System.out.println("Enter Name, Branch & Marks: ");

    	String name = s.next();
    	String branch = s.next();
    	float marks = s.nextFloat();
    	
    	s1.setName(name);
    	s1.setBranch(branch);
    	s1.setMarks(marks);
    	
    	session.persist(s1);
    	t.commit();
    	
    	System.out.println("Data Successfully Saved to Database");
    	session.close();
    	sf.close();

	}

}
