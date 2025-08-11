package com.coforge.training.shopstop.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.coforge.training.shopstop.model.Order;
import com.coforge.training.shopstop.service.OrderService;
import com.coforge.training.shopstop.service.ProductClient;
import com.coforge.training.stopshop.model.Product;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
/**
* Author	:Virendra.1.Kumar
* Date		:Aug 7, 2025
* Time		:10:04:31 AM
* Project	:order-service
*/

@RestController
@RequestMapping("/api")
public class OrderController {
	//Inject instance of OrderService
		@Autowired
		private OrderService orderService;
		
		//Inject instance of FeignClient
		@Autowired
		private ProductClient productClient; 
		
		
		  // http://localhost:8082/order-microservice/api/orders
		@PostMapping("/orders")
		@CircuitBreaker(name = "productService", fallbackMethod = "createOrderFallback")
		public ResponseEntity<Order> createOrder(@RequestBody Order myOrder){
			try {
				 // InterServices Communication . Using feign Client we call getProductById() of product-service
				ResponseEntity<Product> product = productClient.getProductById(myOrder.getProductId());
				System.out.println("Hello"+product.toString());
				if( product.getStatusCode() == HttpStatus.OK) {
					Product p=product.getBody();
					
				if (p == null) {
		            return ResponseEntity.notFound().build();
		        }
				System.out.println("Hello1"+p.toString());
		        myOrder.setTotalPrice(p.getPrice() * myOrder.getQuantity()); //price & Product frm product-ms
		        Order savedOrder = orderService.saveOrder(myOrder);
		        return ResponseEntity.status(HttpStatus.CREATED).body(savedOrder);
				}
				else {
					 return ResponseEntity.status(product.getStatusCode()).build();
				}
		    } catch (Exception e) {
		        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		    }		
		}
		
		 
		  @GetMapping("/orders")
			public ResponseEntity<List<Order>> getAllOrders() {
			    try {
			        List<Order> orders = orderService.getAllOrders();
			        if (orders.isEmpty()) {
			            return ResponseEntity.noContent().build();
			        }
			        return ResponseEntity.ok(orders);
			    } catch (Exception e) {
			        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
			    }
			}
		  
		  
		  // http://localhost:8082/order-microservice/api/orders/products
			//Invoke getAllProducts() method from product-service using feign client
			@GetMapping("/orders/products")
			public ResponseEntity<List<Product>> getAll(){
				ResponseEntity<List<Product>> products=productClient.getAllProducts();
				
				if(products.getStatusCode() == HttpStatus.OK ) {
					List<Product> p=products.getBody();
					return ResponseEntity.ok(p);
				}
				
				else {
					return ResponseEntity.status(products.getStatusCode()).body(null);
				}
			}
}