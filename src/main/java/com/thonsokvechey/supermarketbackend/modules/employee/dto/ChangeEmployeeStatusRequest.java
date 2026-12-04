package com.thonsokvechey.supermarketbackend.modules.employee.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ChangeEmployeeStatusRequest {

    @NotBlank(message = "Employment status is required")
    @Pattern(
            regexp = "^(ACTIVE|INACTIVE|SUSPENDED|TERMINATED)$",
            message = "Employment status must be one of: ACTIVE, INACTIVE, SUSPENDED, TERMINATED"
    )
    private String employmentStatus;
}

