package com.thonsokvechey.supermarketbackend.modules.employee.repository;

import com.thonsokvechey.supermarketbackend.modules.employee.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, UUID> {

    @Query("""
            SELECT DISTINCT e FROM Employee e
            LEFT JOIN FETCH e.user
            LEFT JOIN FETCH e.department
            LEFT JOIN FETCH e.position
            LEFT JOIN FETCH e.manager
            ORDER BY e.createdAt DESC
            """)
    List<Employee> findAllWithDetails();

    @Query("""
            SELECT e FROM Employee e
            LEFT JOIN FETCH e.user
            LEFT JOIN FETCH e.department
            LEFT JOIN FETCH e.position
            LEFT JOIN FETCH e.manager
            WHERE e.id = :id
            """)
    Optional<Employee> findByIdWithDetails(@Param("id") UUID id);

    boolean existsByEmployeeNumberIgnoreCase(String employeeNumber);

    boolean existsByEmployeeNumberIgnoreCaseAndIdNot(String employeeNumber, UUID id);

    boolean existsByUserId(UUID userId);

    boolean existsByUserIdAndIdNot(UUID userId, UUID id);
}

