package com.example.LoginRegisterDemo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.LoginRegisterDemo.entity.Users;
import com.example.LoginRegisterDemo.service.UsersService;
@CrossOrigin(origins = "*")
@RestController

public class UserController {

	@Autowired
	UsersService service;
	
	@PostMapping("/register")
	public void RegisterUser(@RequestBody Users user) {
		  service.RegisterUser(user.getUsername(),user.getPassword() ,user.getEmail());
	}
	@PostMapping("/login")
	public String LoginUser(@RequestBody Users user) {
		System.out.println("Its Working");
		 return service.UserLogin(user.getUsername(),user.getPassword());
		
		  
	}
	
	
	
	 @GetMapping("/profile")
	    public String fetchEmployee()
	    {
	    	return "fetched profile and its working with token only";
	    }
	
}
