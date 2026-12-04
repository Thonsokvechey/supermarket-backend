package com.thonsokvechey.supermarketbackend.modules.employee.dto;

import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UpdateDepartmentRequest {

    private UUID branchId;

    @Size(max = 100, message = "Department name must not exceed 100 characters")
    private String name;

    private String description;

    private Boolean isActive;
}

