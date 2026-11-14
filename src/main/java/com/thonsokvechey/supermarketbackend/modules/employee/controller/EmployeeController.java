package com.thonsokvechey.supermarketbackend.modules.employee.controller;

import com.thonsokvechey.supermarketbackend.modules.employee.dto.ChangeEmployeeStatusRequest;
import com.thonsokvechey.supermarketbackend.modules.employee.dto.CreateEmployeeRequest;
import com.thonsokvechey.supermarketbackend.modules.employee.dto.EmployeeResponse;
import com.thonsokvechey.supermarketbackend.modules.employee.dto.UpdateEmployeeRequest;
import com.thonsokvechey.supermarketbackend.modules.employee.service.EmployeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/employees")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;

    @GetMapping
    public ResponseEntity<List<EmployeeResponse>> getAllEmployees() {
        return ResponseEntity.ok(employeeService.getAllEmployees());
    }

    @PostMapping
    public ResponseEntity<EmployeeResponse> createEmployee(@Valid @RequestBody CreateEmployeeRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(employeeService.createEmployee(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmployeeResponse> getEmployeeById(@PathVariable UUID id) {
        return ResponseEntity.ok(employeeService.getEmployeeById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EmployeeResponse> updateEmployee(
            @PathVariable UUID id,
            @Valid @RequestBody UpdateEmployeeRequest request
    ) {
        return ResponseEntity.ok(employeeService.updateEmployee(id, request));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<EmployeeResponse> changeEmploymentStatus(
            @PathVariable UUID id,
            @Valid @RequestBody ChangeEmployeeStatusRequest request
    ) {
        return ResponseEntity.ok(employeeService.changeEmploymentStatus(id, request));
    }
}

