package com.thonsokvechey.supermarketbackend.modules.employee.service;

import com.thonsokvechey.supermarketbackend.modules.employee.dto.ChangeEmployeeStatusRequest;
import com.thonsokvechey.supermarketbackend.modules.employee.dto.CreateEmployeeRequest;
import com.thonsokvechey.supermarketbackend.modules.employee.dto.EmployeeResponse;
import com.thonsokvechey.supermarketbackend.modules.employee.dto.UpdateEmployeeRequest;

import java.util.List;
import java.util.UUID;

public interface EmployeeService {

    List<EmployeeResponse> getAllEmployees();

    EmployeeResponse createEmployee(CreateEmployeeRequest request);

    EmployeeResponse getEmployeeById(UUID id);

    EmployeeResponse updateEmployee(UUID id, UpdateEmployeeRequest request);

    EmployeeResponse changeEmploymentStatus(UUID id, ChangeEmployeeStatusRequest request);
}

