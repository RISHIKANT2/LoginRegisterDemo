package com.example.LoginRegisterDemo;

import java.io.IOException;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.example.LoginRegisterDemo.entity.Employee;
import com.example.LoginRegisterDemo.entity.Users;
import com.example.LoginRegisterDemo.repository.EmployeeRepo;
import com.example.LoginRegisterDemo.repository.UsersRepository;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtFilter extends OncePerRequestFilter {

	@Autowired
	private JwtUtil jwtUtil;
	
	@Autowired
	UsersRepository userRepo;

	// internally called by jwt filter
	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {

		String authHeader = request.getHeader("Authorization");

		String token = null;
		String username = null;

		if (authHeader != null && authHeader.startsWith("Bearer ")) {
			token = authHeader.substring(7);
			// 01234567
			// Authorization -> Bearer
			// eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJOZWhhIiwiaWF0IjoxNzc4OTk5MzExLCJleHAiOjE3NzkwMDI5MTF9.yhWdqzVPwXTK8WMyLEogNK2N2E3jAyokffjYEC0px38
			username = jwtUtil.extractUsername(token); // extract username from token
		}

		if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {

			Optional<Users> user = userRepo.getByUsername(username);

			if (user.isPresent() && jwtUtil.validateToken(token, user.get().getUsername())) {


				UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(username,
						null, null);

				authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

				SecurityContextHolder.getContext().setAuthentication(authentication);
			}
		}

		filterChain.doFilter(request, response);
	}
}
