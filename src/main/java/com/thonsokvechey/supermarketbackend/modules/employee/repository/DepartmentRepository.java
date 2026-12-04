package com.thonsokvechey.supermarketbackend.modules.employee.repository;

import com.thonsokvechey.supermarketbackend.modules.employee.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface DepartmentRepository extends JpaRepository<Department, UUID> {

    @Query("""
            SELECT d FROM Department d
            JOIN FETCH d.branch
            ORDER BY d.name ASC
            """)
    List<Department> findAllWithBranch();

    @Query("""
            SELECT d FROM Department d
            JOIN FETCH d.branch
            WHERE d.id = :id
            """)
    Optional<Department> findByIdWithBranch(@Param("id") UUID id);

    boolean existsByBranchIdAndNameIgnoreCase(UUID branchId, String name);

    boolean existsByBranchIdAndNameIgnoreCaseAndIdNot(UUID branchId, String name, UUID id);
}
