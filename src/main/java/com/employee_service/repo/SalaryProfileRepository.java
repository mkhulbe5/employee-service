package com.employee_service.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.employee_service.entities.SalaryProfile;

public interface SalaryProfileRepository extends JpaRepository<SalaryProfile, String> {
	List<SalaryProfile> findByTenantIdAndEmployeeIdOrderByEffectiveFromDesc(String tenantId, String employeeId);
}