package com.rt;

import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.bind.annotation.RestController;


@RestController
public class contrlr {
	
	

    @GetMapping("/Hello")
    public String sayHello() {
        return "Hello, Spring Boot is working!";
    }
    
   
}

