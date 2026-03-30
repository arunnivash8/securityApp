package com.example.securityApp;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;

public class AdminController {

	   private UserService service;
	   
	   public AdminController(UserService service) {
		   this.service = service;
	   }
	   
	   @GetMapping("/users")
	   public List<User>getAllUsers(){
		 return  service.getAllUser();
	   }
}
