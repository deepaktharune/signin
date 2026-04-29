package com.contus.application.service;

import com.contus.application.dto.EmployeeRequestDTO;
import com.contus.application.dto.EmployeeResponseDTO;
import com.contus.application.dto.SimplePageResponse;

public interface EmployeeService {

    EmployeeResponseDTO createEmployee(EmployeeRequestDTO dto);

    SimplePageResponse<EmployeeResponseDTO> getAll(int page, int size);
}