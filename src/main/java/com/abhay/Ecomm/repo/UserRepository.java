package com.abhay.Ecomm.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.abhay.Ecomm.model.User;

public interface UserRepository extends JpaRepository<User, Long>{
	public User findByEmail(String email);
}
