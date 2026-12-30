package com.jsp.Spring_security.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.jsp.Spring_security.entity.Users;
import com.jsp.Spring_security.repo.UsersRepo;

@Service
public class MyUserDetails implements UserDetailsService {
	
	@Autowired
	UsersRepo repo;
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		Users userinfo = repo.findByUname(username).orElseThrow(()-> new RuntimeException("User Not Found"));
		return User.builder()
				.username(userinfo.getUname())
				.password(userinfo.getPassword())
				.roles(userinfo.getRole())
				.build();
	}

}
