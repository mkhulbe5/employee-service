package com.employee_service.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.employee_service.entities.SalaryProfile;
import com.employee_service.mapper.EmployeeMapper;
import com.employee_service.payloads.SalaryProfileRequest;
import com.employee_service.repo.SalaryProfileRepository;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class SalaryProfileService {

	private final SalaryProfileRepository repo;

	public SalaryProfileService(SalaryProfileRepository repo) {
		this.repo = repo;
	}

	public SalaryProfile createProfile(SalaryProfileRequest req) {
		SalaryProfile p = EmployeeMapper.toEntity(req);
		p.setCreatedAt(LocalDateTime.now());
		p.setUpdatedAt(LocalDateTime.now());
		return repo.save(p);
	}

	public List<SalaryProfile> listProfiles(String tenantId, String employeeId) {
		return repo.findByTenantIdAndEmployeeIdOrderByEffectiveFromDesc(tenantId, employeeId);
	}

	public SalaryProfile getById(String id) {
		return repo.findById(id).orElse(null);
	}

	public SalaryProfile update(String id, SalaryProfileRequest req) {
		SalaryProfile existing = repo.findById(id)
				.orElseThrow(() -> new IllegalArgumentException("Salary profile not found: " + id));
		if (req.getEffectiveFrom() != null)
			existing.setEffectiveFrom(req.getEffectiveFrom());
		if (req.getEffectiveTo() != null)
			existing.setEffectiveTo(req.getEffectiveTo());
		if (req.getComponentsJson() != null)
			existing.setComponents(req.getComponentsJson());
		existing.setUpdatedAt(LocalDateTime.now());
		return repo.save(existing);
	}

	public void delete(String id) {
		repo.deleteById(id);
	}
}
