package com.thonsokvechey.supermarketbackend.modules.employee.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DepartmentResponse {

    private UUID id;
    private UUID branchId;
    private String branchCode;
    private String branchName;
    private String name;
    private String description;
    private boolean isActive;
}

