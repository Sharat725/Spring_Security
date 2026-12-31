package com.jsp.Spring_security.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.jsp.Spring_security.entity.Users;
import com.jsp.Spring_security.service.UsersService;

@RestController
public class SecurityController {
	
	@Autowired
	UsersService service;
	
	@GetMapping("/wel")
	public String welcome() {
		return "welcome to spring security";
	}
	
	@GetMapping("/hello")
	public String hello() {
		return "hello";
	}
	
	@GetMapping("/bye")
	public String bye() {
		return "bye";
	}
	
	@PostMapping("/save")
	public Users save(@RequestBody Users user) {
		return service.save(user);
	}
	
	@GetMapping("/update")
	public String update() {
		return "Data updated";
	}
	
	@GetMapping("/delete")
	public String delete() {
		return "Data deleted";
	}
	
	@GetMapping("/view")
	public String view() {
		return "Data view";
	}
}
