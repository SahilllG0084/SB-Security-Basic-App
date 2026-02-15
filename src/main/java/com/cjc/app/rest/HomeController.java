package com.cjc.app.rest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {
    
	@GetMapping(value = "/welcome")
	public String handleWelcomeRequest()
	{
		String msg = "Welcome To Spring Boot Security....!";
		
		return msg;
	}
	
	@GetMapping(value = "/home")
	public String handleHomeRequest()
	{
		String msg = "Home Page Loaded....";
		
		return msg;
	}
	
	@GetMapping(value = "/admin")
	public String handleAdminRequest()
	{
		String msg = "Admin Page Loaded....";
		
		return msg;
	}
	
	@GetMapping(value = "/student")
	public String handleStudentRequest()
	{
		String msg = "Student Page Loaded....";
		
		return msg;
	}
	
	@GetMapping(value = "/employee")
	public String handleEmployeeRequest()
	{
		String msg = "Employee Page Loaded....";
		
		return msg;
	}
}
