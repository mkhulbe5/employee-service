package com.employee_service.repo;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.employee_service.entities.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, String> {
	Page<Employee> findByTenantId(String tenantId, Pageable pageable);

	Page<Employee> findByTenantIdAndDepartmentContainingIgnoreCase(String tenantId, String department,
			Pageable pageable);

	Page<Employee> findByTenantIdAndFirstNameContainingIgnoreCaseOrTenantIdAndLastNameContainingIgnoreCase(
			String tenantId1, String firstName, String tenantId2, String lastName, Pageable pageable);
}
