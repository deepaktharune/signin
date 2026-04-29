package com.contus.application.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.contus.application.dto.EmployeeResponseDTO;
import com.contus.application.repository.ProjectRepository;

@Service
public class ProjectService {

    private final ProjectRepository repository;

    public ProjectService(ProjectRepository repository) {
        this.repository = repository;
    }


    public List<EmployeeResponseDTO> getByEmployeeId(Integer employeeId) {

        List<EmployeeResponseDTO> employees =
                repository.getByEmployeeId(employeeId);

        if (employees == null || employees.isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Employee ID " + employeeId + " not found"
            );
        }

        return employees;
    }
        
    }

	