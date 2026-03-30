package com.example.securityApp;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

	
	private UserService service;
	private JwtUtil jwtutil;
	private UserRepository repo;
	private PasswordEncoder encoder;
	
	public AuthController(UserService service,JwtUtil jwtutil, UserRepository repo, PasswordEncoder encoder) {
		this.service = service;
		this.jwtutil = jwtutil;
		this.repo = repo;
		this.encoder = encoder;
	}
	
	@PostMapping("/register")
	public User register(@RequestBody User user) {
		return service.register(user);
	}
	public String login(@RequestBody User user) {
	User dbUser =  repo.findByUsername(user.getUsername())
		          .orElseThrow(() -> new RuntimeException("User not found"));
		      
		      if(encoder.matches(user.getPassword(), dbUser.getPassword())) {
		    	  return jwtutil.generateToken(user.getUsername());
		      }else {
		    	  throw new RuntimeException("Invalid credencials");
		      }
	}
}
