package com.example.LoginRegisterDemo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.LoginRegisterDemo.entity.Employee;
import com.example.LoginRegisterDemo.repository.EmployeeRepo;

@Service
public class EmployeeService {
	
	@Autowired
	EmployeeRepo employeeRepo;
	  
	public void saveEmployee(Employee emp) {
		employeeRepo.save(emp);
	}
	
	public List<Employee> getAllEmployee(){
		return employeeRepo.findAll();
	}
	
	public void updateEmployee(Employee emp) {
		Optional<Employee> empByid= employeeRepo.findById(emp.getId());
		if(empByid.isPresent()) {
			employeeRepo.save(emp);
		}
	}
	
	public Optional<Employee> getEmployeeById(int id) {
		Optional<Employee> empByid= employeeRepo.findById(id);
		
			return empByid;
		
	}
	

}
