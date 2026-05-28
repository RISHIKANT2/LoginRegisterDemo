package com.example.LoginRegisterDemo;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;

import com.example.LoginRegisterDemo.entity.Users;
import com.example.LoginRegisterDemo.repository.UsersRepository;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
public class UserRegisterTest {

	
	@Autowired
	UsersRepository repo;
	
	@Test
	public void RegisterUserTest() {
		Users user= new Users();
		user.setEmail("roshan@gmail.com");
		user.setPassword("5335");
		user.setUsername("roshan");
		
		Users savedUser= repo.save(user);
		
		assertNotNull(savedUser.getId());
	}
	
	@Test
	public void UsergetById() {
		int id= 2;
		
		Users savedUser= repo.getById(id);
		
		assertNotNull(savedUser.getEmail());
	}
}
