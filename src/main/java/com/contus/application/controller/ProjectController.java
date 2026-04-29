package com.contus.application.controller;

import java.io.ByteArrayOutputStream;
import java.io.OutputStreamWriter;
import java.util.List;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import lombok.extern.slf4j.Slf4j;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVPrinter;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.contus.application.dto.EmployeeRequestDTO;
import com.contus.application.dto.EmployeeResponseDTO;
import com.contus.application.dto.SimplePageResponse;
import com.contus.application.service.EmployeeService;
import com.contus.application.service.ProjectService;



import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;




@RestController
@Validated
@Slf4j
@RequestMapping("/api/projects")
public class ProjectController {

    private final ProjectService projectService;
    private final EmployeeService employeeService;
    

    public ProjectController(ProjectService projectService,
                             EmployeeService employeeService) {
        this.projectService = projectService;
        this.employeeService = employeeService;
    }

    @GetMapping("/employees/{employeeId}")
    public List<EmployeeResponseDTO> getByEmployeeId(
            @PathVariable
            @Positive(message = "Invalid")
            Integer employeeId) {

        return projectService.getByEmployeeId(employeeId);
    }


    @PostMapping("/employees")
    public EmployeeResponseDTO createEmployee(
            @Valid @RequestBody EmployeeRequestDTO dto) {

        return employeeService.createEmployee(dto);
    }


    @GetMapping("/employees")
    public SimplePageResponse<EmployeeResponseDTO> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
    	log.info("out source api called with these requests page :{} size:{} Response:{}",page,size,employeeService.getAll(page, size));
        return employeeService.getAll(page, size);
    }


    @GetMapping("/employees/download/csv")
    public ResponseEntity<byte[]> downloadCSV() throws Exception {

        List<EmployeeResponseDTO> employees =
                employeeService.getAll(0, 100).getContent();

        ByteArrayOutputStream out = new ByteArrayOutputStream();

        CSVPrinter csvPrinter = new CSVPrinter(
                new OutputStreamWriter(out),
                CSVFormat.DEFAULT.withHeader(
                        "employeeId",
                        "designation",
                        "name",
                        "email",
                        "projectId",
                        "projectName"
                )
        );

        for (EmployeeResponseDTO emp : employees) {
            csvPrinter.printRecord(
                    emp.getEmployeeId(),
                    emp.getDesignation(),
                    emp.getName(),
                    emp.getEmail(),
                    emp.getProjectId(),
                    emp.getProjectName()
            );
        }

        csvPrinter.flush();
        csvPrinter.close();

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=employees.csv")
                .contentType(MediaType.TEXT_PLAIN)
                .body(out.toByteArray());
    }
    
    
    @GetMapping("/employees/download/excel")
    public ResponseEntity<byte[]> downloadExcel() throws Exception {

        List<EmployeeResponseDTO> employees =
                employeeService.getAll(0, 100).getContent();

        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Employees");

        // Create Header Row
        Row headerRow = sheet.createRow(0);
        headerRow.createCell(0).setCellValue("employeeId");
        headerRow.createCell(1).setCellValue("designation");
        headerRow.createCell(2).setCellValue("name");
        headerRow.createCell(3).setCellValue("email");
        headerRow.createCell(4).setCellValue("projectId");
        headerRow.createCell(5).setCellValue("projectName");

        int rowIndex = 1;

     
        for (EmployeeResponseDTO emp : employees) {
            Row row = sheet.createRow(rowIndex++);
            row.createCell(0).setCellValue(emp.getEmployeeId());
            row.createCell(1).setCellValue(emp.getDesignation());
            row.createCell(2).setCellValue(emp.getName());
            row.createCell(3).setCellValue(emp.getEmail());
            row.createCell(4).setCellValue(emp.getProjectId());
            row.createCell(5).setCellValue(emp.getProjectName());
        }

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        workbook.write(out);
        workbook.close();

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=employees.xlsx")
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(out.toByteArray());
    }

    @GetMapping("/employees/{employeeId}/download/excel")
    public ResponseEntity<byte[]> downloadExcelById(
            @PathVariable Integer employeeId) throws Exception {

        List<EmployeeResponseDTO> employees =
                projectService.getByEmployeeId(employeeId);

        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Employee");

        Row headerRow = sheet.createRow(0);
        headerRow.createCell(0).setCellValue("employeeId");
        headerRow.createCell(1).setCellValue("designation");
        headerRow.createCell(2).setCellValue("name");
        headerRow.createCell(3).setCellValue("email");
        headerRow.createCell(4).setCellValue("projectId");
        headerRow.createCell(5).setCellValue("projectName");

        int rowIndex = 1;

        for (EmployeeResponseDTO emp : employees) {
            Row row = sheet.createRow(rowIndex++);
            row.createCell(0).setCellValue(emp.getEmployeeId());
            row.createCell(1).setCellValue(emp.getDesignation());
            row.createCell(2).setCellValue(emp.getName());
            row.createCell(3).setCellValue(emp.getEmail());
            row.createCell(4).setCellValue(emp.getProjectId());
            row.createCell(5).setCellValue(emp.getProjectName());
        }

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        workbook.write(out);
        workbook.close();

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=employee_" + employeeId + ".xlsx")
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(out.toByteArray());
    }
   
    @GetMapping("/employees/{employeeId}/download/csv")
    public ResponseEntity<byte[]> downloadCSVById(
            @PathVariable Integer employeeId) {

        List<EmployeeResponseDTO> employees =
                projectService.getByEmployeeId(employeeId);

        StringBuilder sb = new StringBuilder();

      
        sb.append("employeeId,designation,name,email,projectId,projectName\n");

   
        for (EmployeeResponseDTO emp : employees) {
            sb.append(emp.getEmployeeId()).append(",")
              .append(emp.getDesignation()).append(",")
              .append(emp.getName()).append(",")
              .append(emp.getEmail()).append(",")
              .append(emp.getProjectId()).append(",")
              .append(emp.getProjectName()).append("\n");
        }

        return ResponseEntity.ok()
                .header("Content-Disposition",
                        "attachment; filename=employee_" + employeeId + ".csv")
                .header("Content-Type", "text/csv")
                .body(sb.toString().getBytes());
    }
}