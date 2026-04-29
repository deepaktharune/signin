package com.contus.application.repository;



import org.springframework.data.jpa.repository.JpaRepository;

import com.contus.application.model.Employee;


public interface EmployeeRepository 
        extends JpaRepository<Employee, Integer> {
	
}
