package com.coforge.training.stopshop.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.coforge.training.stopshop.model.Product;

/**
* Author	:Virendra.1.Kumar
* Date 		:Aug 6, 2025
* Time		:3:33:10 PM
* Project	: product-service
*/

public interface ProductRepository extends JpaRepository<Product, Long> {

}
