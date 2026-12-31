package com.jsp.Spring_security.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.jsp.Spring_security.entity.Users;
import com.jsp.Spring_security.repo.UsersRepo;

@Service
public class UsersService {
	
	@Autowired
	UsersRepo repo;
	
	@Autowired
	PasswordEncoder encoder;
	
	public Users save(Users user) {
		if(repo.existsByUname(user.getUname())) {
			throw new RuntimeException("User already exist");
		}
		user.setPassword(encoder.encode(user.getPassword()));
		return repo.save(user);
	}

}
