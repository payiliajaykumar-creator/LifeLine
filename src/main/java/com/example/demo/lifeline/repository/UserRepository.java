package com.example.demo.lifeline.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.lifeline.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
	
	
	User findByEmail(String email);

	User findByMobileNumber(String mobileNumber);

	List<User> findByBloodGroup(String bloodGroup);

}