package com.coforge.training.productrestapi.repository;

import java.util.List;
import java.util.Optional;

// Change this import
// import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query; // <-- Use this one

import com.coforge.training.productrestapi.model.Dealer;
import com.coforge.training.productrestapi.model.DealerAndAddressProjection;

/**
 * Author  :Virendra.1.Kumar
 * Date    :Aug 4, 2025
 * Time    :3:59:47 AM
 * Project :product-restapi
 */

//Repository for Dealer Registration & Login
public interface DealerRepository extends JpaRepository<Dealer, Long> {
	//By default JpaRepository has pre-defined methods for CRUD operations
	//To fetch a single record based on primary-key field - findById()

	//Custom Methods - To fetch a record/object based on  nonId field - email
	public Optional<Dealer> findByEmail(String email);

	//To fetch a record/object based on lname field - non ID field
	public List<Dealer> findByLname(String lname);

	/*
	 * @Query Annotation is used for defining custom queries in Spring Data JPA.
	 * When you are unable to use the query methods to execute database operations
	 * then you can use @Query to write a more flexible query to fetch data.
	 *
	- @Query Annotation supports both JPQL and native SQL queries.
	- It also supports SpEL expressions.
	- @Param in method arguments to bind query parameter.
	- To define Multiple Joins
	 */
	//Custom Queries - JPQL - Object Oriented Query Language
	@Query("SELECT new com.coforge.training.productrestapi.model.DealerAndAddressProjection"
			+ "(d.id,d.fname,d.lname,d.phoneNo,"
			+ "d.email,a.street,a.city,a.pincode)"
			+ " FROM Dealer d JOIN d.address a")
	List<DealerAndAddressProjection> findSelectedFieldsFromDealerAndAddress();

}
