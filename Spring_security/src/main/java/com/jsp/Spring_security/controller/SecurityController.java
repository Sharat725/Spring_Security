package com.jsp.Spring_security.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SecurityController {
	
	@GetMapping("/wel")
	public String welcome() {
		return "welcome to spring security";
	}
}
