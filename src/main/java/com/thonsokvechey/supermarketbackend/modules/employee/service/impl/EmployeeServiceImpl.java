package com.thonsokvechey.supermarketbackend.modules.employee.service.impl;

import com.thonsokvechey.supermarketbackend.modules.auth.entity.User;
import com.thonsokvechey.supermarketbackend.modules.auth.repository.UserRepository;
import com.thonsokvechey.supermarketbackend.modules.employee.dto.ChangeEmployeeStatusRequest;
import com.thonsokvechey.supermarketbackend.modules.employee.dto.CreateEmployeeRequest;
import com.thonsokvechey.supermarketbackend.modules.employee.dto.EmployeeResponse;
import com.thonsokvechey.supermarketbackend.modules.employee.dto.UpdateEmployeeRequest;
import com.thonsokvechey.supermarketbackend.modules.employee.entity.Department;
import com.thonsokvechey.supermarketbackend.modules.employee.entity.Employee;
import com.thonsokvechey.supermarketbackend.modules.employee.entity.Position;
import com.thonsokvechey.supermarketbackend.modules.employee.repository.DepartmentRepository;
import com.thonsokvechey.supermarketbackend.modules.employee.repository.EmployeeRepository;
import com.thonsokvechey.supermarketbackend.modules.employee.repository.PositionRepository;
import com.thonsokvechey.supermarketbackend.modules.employee.service.EmployeeService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final UserRepository userRepository;
    private final DepartmentRepository departmentRepository;
    private final PositionRepository positionRepository;

    @Override
    @Transactional(readOnly = true)
    public List<EmployeeResponse> getAllEmployees() {
        return employeeRepository.findAllWithDetails().stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public EmployeeResponse createEmployee(CreateEmployeeRequest request) {
        String employeeNumber = request.getEmployeeNumber().trim();
        if (employeeRepository.existsByEmployeeNumberIgnoreCase(employeeNumber)) {
            throw new IllegalArgumentException("Employee number '" + employeeNumber + "' already exists");
        }

        User user = null;
        if (request.getUserId() != null) {
            if (employeeRepository.existsByUserId(request.getUserId())) {
                throw new IllegalArgumentException("User ID '" + request.getUserId() + "' is already linked to another employee");
            }
            user = userRepository.findById(request.getUserId())
                    .orElseThrow(() -> new EntityNotFoundException("User not found with id: " + request.getUserId()));
        }

        Department department = null;
        if (request.getDepartmentId() != null) {
            department = departmentRepository.findById(request.getDepartmentId())
                    .orElseThrow(() -> new EntityNotFoundException("Department not found with id: " + request.getDepartmentId()));
        }

        Position position = null;
        if (request.getPositionId() != null) {
            position = positionRepository.findById(request.getPositionId())
                    .orElseThrow(() -> new EntityNotFoundException("Position not found with id: " + request.getPositionId()));
        }

        Employee manager = null;
        if (request.getManagerEmployeeId() != null) {
            manager = employeeRepository.findById(request.getManagerEmployeeId())
                    .orElseThrow(() -> new EntityNotFoundException("Manager employee not found with id: " + request.getManagerEmployeeId()));
        }

        String status = (request.getEmploymentStatus() != null && !request.getEmploymentStatus().isBlank())
                ? request.getEmploymentStatus().trim().toUpperCase()
                : "ACTIVE";

        Employee employee = Employee.builder()
                .user(user)
                .employeeNumber(employeeNumber)
                .department(department)
                .position(position)
                .manager(manager)
                .fullName(request.getFullName().trim())
                .phone(request.getPhone())
                .email(request.getEmail())
                .address(request.getAddress())
                .hireDate(request.getHireDate())
                .employmentStatus(status)
                .build();

        Employee saved = employeeRepository.save(employee);
        return toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public EmployeeResponse getEmployeeById(UUID id) {
        Employee employee = employeeRepository.findByIdWithDetails(id)
                .orElseThrow(() -> new EntityNotFoundException("Employee not found with id: " + id));
        return toResponse(employee);
    }

    @Override
    @Transactional
    public EmployeeResponse updateEmployee(UUID id, UpdateEmployeeRequest request) {
        Employee employee = employeeRepository.findByIdWithDetails(id)
                .orElseThrow(() -> new EntityNotFoundException("Employee not found with id: " + id));

        if (request.getEmployeeNumber() != null && !request.getEmployeeNumber().isBlank()) {
            String employeeNumber = request.getEmployeeNumber().trim();
            if (employeeRepository.existsByEmployeeNumberIgnoreCaseAndIdNot(employeeNumber, id)) {
                throw new IllegalArgumentException("Employee number '" + employeeNumber + "' already exists");
            }
            employee.setEmployeeNumber(employeeNumber);
        }

        if (request.getUserId() != null) {
            if (employeeRepository.existsByUserIdAndIdNot(request.getUserId(), id)) {
                throw new IllegalArgumentException("User ID '" + request.getUserId() + "' is already linked to another employee");
            }
            User user = userRepository.findById(request.getUserId())
                    .orElseThrow(() -> new EntityNotFoundException("User not found with id: " + request.getUserId()));
            employee.setUser(user);
        }

        if (request.getDepartmentId() != null) {
            Department department = departmentRepository.findById(request.getDepartmentId())
                    .orElseThrow(() -> new EntityNotFoundException("Department not found with id: " + request.getDepartmentId()));
            employee.setDepartment(department);
        }

        if (request.getPositionId() != null) {
            Position position = positionRepository.findById(request.getPositionId())
                    .orElseThrow(() -> new EntityNotFoundException("Position not found with id: " + request.getPositionId()));
            employee.setPosition(position);
        }

        if (request.getManagerEmployeeId() != null) {
            if (request.getManagerEmployeeId().equals(id)) {
                throw new IllegalArgumentException("An employee cannot be their own manager");
            }
            Employee manager = employeeRepository.findById(request.getManagerEmployeeId())
                    .orElseThrow(() -> new EntityNotFoundException("Manager employee not found with id: " + request.getManagerEmployeeId()));
            employee.setManager(manager);
        }

        if (request.getFullName() != null && !request.getFullName().isBlank()) {
            employee.setFullName(request.getFullName().trim());
        }

        if (request.getPhone() != null) {
            employee.setPhone(request.getPhone());
        }

        if (request.getEmail() != null) {
            employee.setEmail(request.getEmail());
        }

        if (request.getAddress() != null) {
            employee.setAddress(request.getAddress());
        }

        if (request.getHireDate() != null) {
            employee.setHireDate(request.getHireDate());
        }

        if (request.getEmploymentStatus() != null && !request.getEmploymentStatus().isBlank()) {
            employee.setEmploymentStatus(request.getEmploymentStatus().trim().toUpperCase());
        }

        Employee saved = employeeRepository.save(employee);
        return toResponse(saved);
    }

    @Override
    @Transactional
    public EmployeeResponse changeEmploymentStatus(UUID id, ChangeEmployeeStatusRequest request) {
        Employee employee = employeeRepository.findByIdWithDetails(id)
                .orElseThrow(() -> new EntityNotFoundException("Employee not found with id: " + id));

        employee.setEmploymentStatus(request.getEmploymentStatus().trim().toUpperCase());
        Employee saved = employeeRepository.save(employee);
        return toResponse(saved);
    }

    private EmployeeResponse toResponse(Employee employee) {
        return EmployeeResponse.builder()
                .id(employee.getId())
                .userId(employee.getUser() != null ? employee.getUser().getId() : null)
                .username(employee.getUser() != null ? employee.getUser().getUsername() : null)
                .employeeNumber(employee.getEmployeeNumber())
                .departmentId(employee.getDepartment() != null ? employee.getDepartment().getId() : null)
                .departmentName(employee.getDepartment() != null ? employee.getDepartment().getName() : null)
                .positionId(employee.getPosition() != null ? employee.getPosition().getId() : null)
                .positionTitle(employee.getPosition() != null ? employee.getPosition().getTitle() : null)
                .managerEmployeeId(employee.getManager() != null ? employee.getManager().getId() : null)
                .managerFullName(employee.getManager() != null ? employee.getManager().getFullName() : null)
                .fullName(employee.getFullName())
                .phone(employee.getPhone())
                .email(employee.getEmail())
                .address(employee.getAddress())
                .hireDate(employee.getHireDate())
                .employmentStatus(employee.getEmploymentStatus())
                .createdAt(employee.getCreatedAt())
                .updatedAt(employee.getUpdatedAt())
                .build();
    }
}

