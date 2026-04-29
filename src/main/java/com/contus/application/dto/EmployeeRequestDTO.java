package com.contus.application.dto;

import jakarta.persistence.Column;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EmployeeRequestDTO {

	@Positive(message = "Employee ID must be greater than 0")
    private Integer employeeId; // optional for update

    @NotBlank(message = "Designation is required")
    @Size(min = 3, max = 50)
    private String designation;

    @NotBlank(message = "Name is required")
    @Size(min = 3, max = 50)
    private String name;

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    @Column(unique = true)
    private String email;

    private Integer projectId; // optional

    @NotBlank(message = "Project name is required")
    private String projectName;
}
