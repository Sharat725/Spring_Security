package com.jsp.Spring_security.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jsp.Spring_security.entity.Users;

public interface UsersRepo extends JpaRepository<Users, Integer>{
	Optional<Users> findByUname(String username);
	
	boolean existsByUname(String username);
}
