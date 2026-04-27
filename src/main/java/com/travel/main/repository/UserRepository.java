package com.travel.main.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.travel.main.model.User;

public interface UserRepository extends JpaRepository<User, Integer>{

	
	public User findByEmail(String email);
}
