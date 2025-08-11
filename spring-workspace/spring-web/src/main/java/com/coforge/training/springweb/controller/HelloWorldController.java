package com.coforge.training.springweb.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
* Author	:Virendra.1.Kumar
* Date		:Jul 30, 2025
* Time		:2:44:11 PM
* Project	:spring-web
*/

@Controller
public class HelloWorldController {

	@GetMapping("/hello")
	public String sayHello() {
		return "hello"; //return view to FC (Front Controller) -- response to client
	}
	
	@GetMapping("/noida")
	public String getCoforge() {
		return "coforge";
	}
	/* Work Flow Spring MVC Application
	 * Client --> Request (index.jsp) --> FrontController(Web.xml)
	 *   --> Controller (HelloWorldController)  --> response(hello.jsp)
	 */
}
