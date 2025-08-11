package com.coforge.training.springweb.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import jakarta.servlet.http.HttpServletRequest;

/**
 * Author	:Virendra.1.Kumar
 * Date		:Jul 31, 2025
 * Time		:9:58:43 AM
 * Project	:spring-web
 */

@Controller
public class LoginContoller {

	@GetMapping("/login")
	public String showLoginForm() {
		return "login"; //returns view
	}

	//	@GetMapping("/bye")
	//	public String showLoginForm1() {
	//		return "signin";
	//	}
	//	
	@PostMapping("/process")
	public String checkUser(HttpServletRequest req, Model m) {
		String uname=req.getParameter("uname");
		String password=req.getParameter("psw");

		if(password.equals("testing"))
		{
			String msg="Welcome "+uname;
			m.addAttribute("message", msg);
			return "success"; //return view + model (success + uname)
		}
		else
		{
			String msg="Sorry "+uname+". You entered Incorrect Password.";
			m.addAttribute("message", msg);
			return "errorPage"; //return view + model (success + uname)
		}
	}
}
