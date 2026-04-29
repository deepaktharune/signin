package com.contus.application.dto;

import java.io.Serializable;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Getter
@Setter
@NoArgsConstructor
public class EmployeeResponseDTO implements Serializable {
	  private static final long serialVersionUID = 1L;

    private Integer employeeId;
    private String designation;
    private String name;
    private String email;
    private Integer projectId;
    private String projectName;

    // Constructor for JPQL projection
    public EmployeeResponseDTO(Integer employeeId,
                               String designation,
                               String name,
                               String email,
                               Integer projectId,
                               String projectName) {
        this.employeeId = employeeId;
        this.designation = designation;
        this.name = name;
        this.email = email;
        this.projectId = projectId;
        this.projectName = projectName;
    }
}
