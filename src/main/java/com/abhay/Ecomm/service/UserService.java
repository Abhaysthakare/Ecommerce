package com.abhay.Ecomm.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.abhay.Ecomm.model.User;
import com.abhay.Ecomm.repo.UserRepository;

@Service
public class UserService {
	@Autowired
	private UserRepository userRepository;

	public User registerUser(User user) {
		try {
			User newUser= userRepository.save(user);
			System.out.println("User added successfully");
			return newUser;
		}catch(Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	public User loginUser(String email,String password) {
		User user=userRepository.findByEmail(email);
		if(user!=null&&user.getPassword().equals(password))
		{
			return user;
		}
		return null;
	}

	public List<User> getAllUsers() {
		// TODO Auto-generated method stub
		return userRepository.findAll();
	}
}
