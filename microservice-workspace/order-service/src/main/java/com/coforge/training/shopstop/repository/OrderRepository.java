package com.coforge.training.shopstop.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.coforge.training.shopstop.model.Order;

/**
* Author	:Virendra.1.Kumar
* Date 		:Aug 7, 2025
* Time		:10:02:38 AM
* Project	: order-service
*/

public interface OrderRepository extends JpaRepository<Order, Long> {

}