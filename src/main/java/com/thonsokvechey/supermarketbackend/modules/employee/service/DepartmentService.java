package com.thonsokvechey.supermarketbackend.modules.employee.service;

import com.thonsokvechey.supermarketbackend.modules.employee.dto.CreateDepartmentRequest;
import com.thonsokvechey.supermarketbackend.modules.employee.dto.DepartmentResponse;
import com.thonsokvechey.supermarketbackend.modules.employee.dto.UpdateDepartmentRequest;

import java.util.List;
import java.util.UUID;

public interface DepartmentService {

    List<DepartmentResponse> getAllDepartments();

    DepartmentResponse createDepartment(CreateDepartmentRequest request);

    DepartmentResponse updateDepartment(UUID id, UpdateDepartmentRequest request);
}

