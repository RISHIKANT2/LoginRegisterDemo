package com.example.LoginRegisterDemo.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.LoginRegisterDemo.JwtUtil;
import com.example.LoginRegisterDemo.entity.Users;
import com.example.LoginRegisterDemo.repository.UsersRepository;

import jakarta.transaction.Transactional;

@Service
public class UsersService {

	@Autowired
	UsersRepository userRepo;
	
	@Autowired 
	PasswordEncoder passwordEncoder;
	
	@Autowired
	JwtUtil utility;
	
	@Transactional
	public String UserLogin(String username,String password) {
		Optional<Users> user= userRepo.getByUsername(username);
		if(user.isPresent()&&  passwordEncoder.matches(password,user.get().getPassword())) {
			return utility.generateToken(username);
		}
		return "Invalid Username or Password";
	}
	
	public Users RegisterUser(String username,String password,String email) {
		String simplepass = password;
		String encodedpassword = passwordEncoder.encode(simplepass);
		Users user=new Users();
		user.setPassword(encodedpassword);
		user.setEmail(email);
		user.setUsername(username);
		
		return userRepo.save(user);
	}
	
}
