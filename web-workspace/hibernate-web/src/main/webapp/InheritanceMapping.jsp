<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page
	import="org.hibernate.*,
            		org.hibernate.cfg.Configuration,
            		com.coforge.training.hibernateweb.Person,
            		com.coforge.training.hibernateweb.Candidate,
            		java.util.*"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Inheritance Mapping</title>
</head>
<body>
	<h1>Inheritance Mapping Demo</h1>
	<%
	Configuration cfg = new Configuration();
	cfg.configure("hibernate.cfg.xml");
	SessionFactory factory = cfg.buildSessionFactory();
	Session sess = factory.openSession();
	sess.beginTransaction(); 
	
	

	Person person = new Person("Steve", "Balmer");
	sess.save(person);

	java.util.Date utilDate = new java.util.Date(); // Get the current date and time
	java.sql.Date sqlDate = new java.sql.Date(utilDate.getTime());
	
	Candidate cd = new Candidate("James", "Gosling", sqlDate, "Marketing");
	sess.save(cd);
	out.println("Executed Sucessfully");
	sess.getTransaction().commit();
	sess.close();

	sess = factory.openSession();
	Person p = (Person) sess.get(Person.class, person.getPersonId());
	out.println(p);
	sess.close();
	factory.close();
	%>
</body>
</html>