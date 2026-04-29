package com.contus.application.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.contus.application.dto.EmployeeResponseDTO;
import com.contus.application.model.Project;

public interface ProjectRepository extends JpaRepository<Project, Integer> {

    @Query("SELECT new com.contus.application.dto.EmployeeResponseDTO(" +
           "e.employeeId, e.designation, l.name, l.email, " +
           "p.projectId, p.projectName) " +
           "FROM Project p " +
           "JOIN p.employee e " +
           "JOIN e.login l " +
           "WHERE e.employeeId = :employeeId")
    List<EmployeeResponseDTO> getByEmployeeId(
            @Param("employeeId") Integer employeeId);
}
