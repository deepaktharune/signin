			package com.contus.application.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.contus.application.dto.EmployeeRequestDTO;
import com.contus.application.dto.EmployeeResponseDTO;
import com.contus.application.dto.SimplePageResponse;
import com.contus.application.model.Employee;
import com.contus.application.model.Login;
import com.contus.application.repository.EmployeeRepository;
import com.contus.application.repository.LoginRepository;
import com.contus.application.repository.ProjectRepository;
import org.springframework.cache.annotation.Cacheable;

import com.contus.application.kafka.KafkaProducerService;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final LoginRepository loginRepository;
    private final EmployeeRepository employeeRepository;
    private final ProjectRepository projectRepository;
    private final KafkaProducerService kafkaProducer;
    
    public EmployeeServiceImpl(LoginRepository loginRepository,
            EmployeeRepository employeeRepository,
            ProjectRepository projectRepository,
            KafkaProducerService kafkaProducer) {

this.loginRepository = loginRepository;
this.employeeRepository = employeeRepository;
this.projectRepository = projectRepository;
this.kafkaProducer = kafkaProducer;   // 🔥 Added
}

    // =========================
    // CREATE EMPLOYEE
    // =========================
    @Override
    public EmployeeResponseDTO createEmployee(EmployeeRequestDTO dto) {

        if (loginRepository.existsByEmail(dto.getEmail())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Email already exists"
            );
        }

        // Save Login
        Login login = new Login();
        login.setName(dto.getName());
        login.setEmail(dto.getEmail());
        login = loginRepository.save(login);

        // Save Employee
        Employee employee = new Employee();
        employee.setDesignation(dto.getDesignation());
        employee.setLogin(login);
        employee = employeeRepository.save(employee);
        
     // 🔥 Send Kafka Event
        kafkaProducer.sendEmployeeCreatedEvent(
                "Employee Created with ID: " + employee.getEmployeeId()
        );

        return new EmployeeResponseDTO(
                employee.getEmployeeId(),
                employee.getDesignation(),
                login.getName(),
                login.getEmail(),
                null,
                null
        );
    }

    @Override
    @Cacheable(
        value = "employees",
        key = "#page + '-' + #size"
    )
    public SimplePageResponse<EmployeeResponseDTO> getAll(int page, int size) {

        System.out.println("Fetching from DB...");

        Page<Employee> employeePage =
                employeeRepository.findAll(PageRequest.of(page, size));

        List<EmployeeResponseDTO> responseList =
                employeePage.getContent()
                        .stream()
                        .flatMap(employee ->
                                projectRepository
                                        .getByEmployeeId(employee.getEmployeeId())
                                        .stream()
                        )
                        .collect(Collectors.toList());

        return new SimplePageResponse<>(
                responseList,
                page,
                employeePage.getTotalPages()
        );
    }
}
    