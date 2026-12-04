package com.thonsokvechey.supermarketbackend.modules.employee.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateEmployeeRequest {

    private UUID userId;

    @NotBlank(message = "Employee number is required")
    @Size(max = 30, message = "Employee number must not exceed 30 characters")
    private String employeeNumber;

    private UUID departmentId;

    private UUID positionId;

    private UUID managerEmployeeId;

    @NotBlank(message = "Full name is required")
    @Size(max = 150, message = "Full name must not exceed 150 characters")
    private String fullName;

    @Size(max = 30, message = "Phone must not exceed 30 characters")
    private String phone;

    @Email(message = "Invalid email format")
    @Size(max = 150, message = "Email must not exceed 150 characters")
    private String email;

    private String address;

    private LocalDate hireDate;

    @Pattern(
            regexp = "^(ACTIVE|INACTIVE|SUSPENDED|TERMINATED)$",
            message = "Employment status must be one of: ACTIVE, INACTIVE, SUSPENDED, TERMINATED"
    )
    private String employmentStatus;
}

