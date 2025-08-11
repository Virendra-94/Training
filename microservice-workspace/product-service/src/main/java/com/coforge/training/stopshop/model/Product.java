package com.coforge.training.stopshop.model;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

/**
* Author	:Virendra.1.Kumar
* Date 		:Aug 6, 2025
* Time		:3:20:35 PM
* Project	: product-service
*/

@Entity
@Data
@Table(name = "product")
public class Product {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private double price;
    private String description;
}
