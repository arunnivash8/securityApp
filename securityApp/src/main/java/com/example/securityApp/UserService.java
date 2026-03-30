package com.example.securityApp;

import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

	
	 private UserRepository repo;
	 
	 private PasswordEncoder encoder;
	 
	 public UserService(UserRepository repo ,PasswordEncoder encoder) {
		 this.repo = repo;
		 this.encoder = encoder;
	 }
	 
	 public User register(User user) {
		 user.setPassword(encoder.encode(user.getPassword()));
		 return repo.save(user);
	 }
	 public List<User> getAllUser(){
		 return repo.findAll();
	 }
	 
}
