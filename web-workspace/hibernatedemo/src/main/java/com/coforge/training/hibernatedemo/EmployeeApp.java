package com.coforge.training.hibernatedemo;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

/**
 * Hibernate program to persist Employee object using XML Configuration
 *
 */
public class EmployeeApp 
{
    public static void main( String[] args )
    {
        //It is used to configure hibernate App
    	Configuration cfg = new Configuration();
    	cfg.configure("hibernate.cfg.xml");
    	
    	// It is a factory of sessions
    	SessionFactory sf = cfg.buildSessionFactory();
    	
    	//Create physical connection with db
    	Session session = sf.openSession();
    	Transaction t = session.beginTransaction();
    	
    	Employee e1 = new Employee();
    	
    	e1.setId(105);
    	e1.setFirstName("Arijit");
    	e1.setLastName("Singh");
    	e1.setDept("Singer");
    	e1.setSalary(60000.00f);
    	
    	session.persist(e1); //Save Object to DB
    	t.commit();
    	
    	System.out.println("Data Successfully Saved to Database");
    	session.close();
    	sf.close();
    }
}
