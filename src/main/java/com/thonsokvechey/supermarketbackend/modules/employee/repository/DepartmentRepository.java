package com.thonsokvechey.supermarketbackend.modules.employee.repository;

import com.thonsokvechey.supermarketbackend.modules.employee.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface DepartmentRepository extends JpaRepository<Department, UUID> {
}

