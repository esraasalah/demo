package com.esraa.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController  // is a specialized version of the @Controller annotation,
                //specifically designed for building RESTful web services. 
                //It serves as a convenience annotation that combines both @Controller and @ResponseBody


@RequestMapping("/api/demo")
public class HelloController {
	
	
	@GetMapping("/hello")
	public String hello()
	{
		
		return "hello in swagger" ;
		
	}

	
	
	

	@GetMapping("/hello2")
	public String hello2()
	{
		
		return "hello2 in swagger" ;
		
	}
	
	
	
}
