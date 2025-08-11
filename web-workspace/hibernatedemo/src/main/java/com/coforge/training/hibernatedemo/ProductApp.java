package com.coforge.training.hibernatedemo;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
/*
 * Hibernate program to save Product Object using XML Configuration
 */
public class ProductApp {

	public static void main(String[] args) {
		
		 //It is used to configure hibernate App
    	Configuration cfg = new Configuration();
    	cfg.configure("hibernate.cfg.xml");
    	
    	// It is a factory of sessions
    	SessionFactory sf = cfg.buildSessionFactory();
    	
    	//Create physical connection with db
    	Session session = sf.openSession();
    	Transaction t = session.beginTransaction();
    	
//    	Product p1 = new Product("HP Printer", "Laser Print Quality", 25000.00f);
//    	Product p2 = new Product("Lenovo IdeaPad3", "Ryzen 5 5500U", 47000.00f);
//    	Product p3 = new Product("Canon Pixma G3036", "Color Printer with WiFi", 15000.00f);
    	Product p4 = new Product("Dell Mouse", "Best DPI", 1000.00f);
    	Product p5 = new Product("Zebronics Headphone", "Hihg Base with New Color", 1500.00f);
    	
    	session.persist(p4); //Save Object to DB
    	session.persist(p5);
//    	session.persist(p3);
    	t.commit();
    	
    	System.out.println("Data Successfully Saved to Database");
    	session.close();
    	sf.close();

	}

}
