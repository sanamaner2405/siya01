package com.rt;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.rt.entities.Student;


@RestController
public class HomeController {

	@GetMapping("/hellow")
	public String Sayhello(){
		return " hello siya how are you";
		
	}
	@PostMapping("/stdData")
	public String stdData(@RequestBody Student st){
	System.out.println(st);
		return "Student added succesfully";
		
	}
}
