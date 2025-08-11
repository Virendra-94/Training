package com.coforge.training.productrestapi.repository;

import java.util.List;

import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;

import com.coforge.training.productrestapi.model.Product;

/**
* Author  :Virendra.1.Kumar
* Date    :Aug 3, 2025
* Time    :11:28:04 PM
* Project :product-restapi
*/

/*JPA Repository is mainly used for managing the data in a Spring Boot Application. 
* JpaRepository is particularly a JPA specific extension for Repository.
* Jpa Repository contains the APIs for basic CRUD operations, the APIS for 
* pagination, and the APIs for sorting.
* This Layer interacts with Database
*/
//Wrapper class- primitive data types considered as Objects
//Integer, Float, Long, Double
public interface ProductRepository extends JpaRepository<Product, Long> {
	


/* Long is data type of @Id field of Product Class
	 * 
	 * This interface has save(),findAll(),findById(),deleteById(),count()
       etc.. inbuilt methods of jpa repository for various database operations.
       
       This interface will be implemented by class automatically
	 */
	
	@Query("SELECT p FROM PRODUCT p WHERE LOWER(REPLACE(p.name,' ', ''))LIKE "+"LOWER (CONCAT(REPLACE(:name,'',''),'%'))")
	List<Product> findProductsByNameContainingIgnoreCase(@Param("name")String name);
}
