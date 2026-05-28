package com.example.LoginRegisterDemo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.LoginRegisterDemo.entity.Employee;
import com.example.LoginRegisterDemo.service.EmployeeService;

@CrossOrigin(origins = "*")
@RestController
public class EmployeeController {

	
	@Autowired
	EmployeeService empService;
	
	@GetMapping("/home")
	public List<Employee> getAllEmployee(){
		return empService.getAllEmployee();
	}
	
	
}
