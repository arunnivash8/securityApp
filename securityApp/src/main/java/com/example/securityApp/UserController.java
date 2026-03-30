package com.example.securityApp;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user")
public class UserController {

	
	
	private JwtUtil jwtutil;
	private UserRepository repo;
	
	
	public UserController(JwtUtil jwtutil, UserRepository repo) {
		this.jwtutil = jwtutil;
		this.repo = repo;
		
	}
	
	@GetMapping("/me")
	public User getProfile(@RequestHeader("Authorization") String token) {
		      String jwt = token.substring(7);
		      String username =  jwtutil.extractUsername(jwt);
		      
		      return repo.findByUsername(username)
		    		     .orElseThrow(() -> new RuntimeException("User not found"));
	}
}
