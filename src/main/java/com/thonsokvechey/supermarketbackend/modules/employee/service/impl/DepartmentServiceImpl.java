package com.thonsokvechey.supermarketbackend.modules.employee.service.impl;

import com.thonsokvechey.supermarketbackend.modules.employee.dto.CreateDepartmentRequest;
import com.thonsokvechey.supermarketbackend.modules.employee.dto.DepartmentResponse;
import com.thonsokvechey.supermarketbackend.modules.employee.dto.UpdateDepartmentRequest;
import com.thonsokvechey.supermarketbackend.modules.employee.entity.Department;
import com.thonsokvechey.supermarketbackend.modules.employee.repository.DepartmentRepository;
import com.thonsokvechey.supermarketbackend.modules.employee.service.DepartmentService;
import com.thonsokvechey.supermarketbackend.modules.finance.entity.Branch;
import com.thonsokvechey.supermarketbackend.modules.finance.repository.BranchRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentRepository departmentRepository;
    private final BranchRepository branchRepository;

    @Override
    @Transactional(readOnly = true)
    public List<DepartmentResponse> getAllDepartments() {
        return departmentRepository.findAllWithBranch().stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public DepartmentResponse createDepartment(CreateDepartmentRequest request) {
        Branch branch = branchRepository.findById(request.getBranchId())
                .orElseThrow(() -> new EntityNotFoundException("Branch not found with id: " + request.getBranchId()));

        String name = request.getName().trim();
        if (departmentRepository.existsByBranchIdAndNameIgnoreCase(branch.getId(), name)) {
            throw new IllegalArgumentException("Department '" + name + "' already exists in branch '" + branch.getName() + "'");
        }

        Department department = Department.builder()
                .branch(branch)
                .name(name)
                .description(request.getDescription())
                .isActive(request.getIsActive() == null || request.getIsActive())
                .build();

        Department saved = departmentRepository.save(department);
        return toResponse(saved);
    }

    @Override
    @Transactional
    public DepartmentResponse updateDepartment(UUID id, UpdateDepartmentRequest request) {
        Department department = departmentRepository.findByIdWithBranch(id)
                .orElseThrow(() -> new EntityNotFoundException("Department not found with id: " + id));

        Branch targetBranch = department.getBranch();
        if (request.getBranchId() != null && !request.getBranchId().equals(targetBranch.getId())) {
            targetBranch = branchRepository.findById(request.getBranchId())
                    .orElseThrow(() -> new EntityNotFoundException("Branch not found with id: " + request.getBranchId()));
            department.setBranch(targetBranch);
        }

        String targetName = (request.getName() != null && !request.getName().isBlank())
                ? request.getName().trim()
                : department.getName();

        if (departmentRepository.existsByBranchIdAndNameIgnoreCaseAndIdNot(targetBranch.getId(), targetName, id)) {
            throw new IllegalArgumentException("Department '" + targetName + "' already exists in branch '" + targetBranch.getName() + "'");
        }

        department.setName(targetName);

        if (request.getDescription() != null) {
            department.setDescription(request.getDescription());
        }

        if (request.getIsActive() != null) {
            department.setActive(request.getIsActive());
        }

        Department saved = departmentRepository.save(department);
        return toResponse(saved);
    }

    private DepartmentResponse toResponse(Department department) {
        return DepartmentResponse.builder()
                .id(department.getId())
                .branchId(department.getBranch().getId())
                .branchCode(department.getBranch().getCode())
                .branchName(department.getBranch().getName())
                .name(department.getName())
                .description(department.getDescription())
                .isActive(department.isActive())
                .build();
    }
}

