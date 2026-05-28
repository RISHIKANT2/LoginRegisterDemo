package com.example.LoginRegisterDemo;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import com.example.LoginRegisterDemo.entity.Users;
import com.example.LoginRegisterDemo.repository.UsersRepository;
import com.example.LoginRegisterDemo.service.UsersService;


@ExtendWith(MockitoExtension.class)
public class UserRegisterMockitoTest {

	 @Mock
	    private UsersRepository repo;
	 
	 @Mock
	    private PasswordEncoder passwordEncoder;

	    @InjectMocks
	    private UsersService serve;

	    @Test
	    void savePersonTest() {

	        // Step 1: Create input object
	        Users user =new Users();
	        user.setId(1);
	        user.setUsername("Rahul");
	        user.setPassword("123442");
	        user.setEmail("rahul@gmail.com");
	        

	        // Step 2: Define mock behavior
	        given(passwordEncoder.encode(user.getPassword()))
            .willReturn("encodedPassword");
	        
	        
	        when(repo.save(any(Users.class)))
	                .thenReturn(user);

	        // Step 3: Call service method
	        Users savedPerson =
	                serve.RegisterUser(user.getUsername(),user.getPassword(),user.getEmail());

	        // Step 4: Assertions
	        assertThat(savedPerson)
	                .isNotNull();

	        assertThat(savedPerson.getUsername())
	                .isEqualTo("Rahul");

	        // Step 5: Verify method call
	        verify(repo).save(user);
	    }
	
}
