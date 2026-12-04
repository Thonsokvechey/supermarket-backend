package com.thonsokvechey.supermarketbackend.modules.employee.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeResponse {

    private UUID id;
    private UUID userId;
    private String username;
    private String employeeNumber;
    private UUID departmentId;
    private String departmentName;
    private UUID positionId;
    private String positionTitle;
    private UUID managerEmployeeId;
    private String managerFullName;
    private String fullName;
    private String phone;
    private String email;
    private String address;
    private LocalDate hireDate;
    private String employmentStatus;
    private OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;
}

