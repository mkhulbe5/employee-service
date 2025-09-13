package com.employee_service.mapper;

import com.employee_service.entities.Employee;
import com.employee_service.entities.SalaryProfile;
import com.employee_service.payloads.EmployeeRequest;
import com.employee_service.payloads.EmployeeResponse;
import com.employee_service.payloads.SalaryProfileRequest;
import com.employee_service.payloads.SalaryProfileResponse;

public class EmployeeMapper {

	public static EmployeeResponse toResponse(Employee e) {
		if (e == null)
			return null;
		EmployeeResponse r = new EmployeeResponse();
		r.setId(e.getId());
		r.setTenantId(e.getTenantId());
		r.setEmployeeCode(e.getEmployeeCode());
		r.setFirstName(e.getFirstName());
		r.setLastName(e.getLastName());
		r.setEmail(e.getEmail());
		r.setPhone(e.getPhone());
		r.setDob(e.getDob());
		r.setJoinDate(e.getJoinDate());
		r.setManagerId(e.getManagerId());
		r.setJobTitle(e.getJobTitle());
		r.setDepartment(e.getDepartment());
		r.setStatus(e.getStatus());
		r.setCreatedAt(e.getCreatedAt());
		r.setUpdatedAt(e.getUpdatedAt());
		return r;
	}

	public static Employee toEntity(EmployeeRequest req) {
		if (req == null)
			return null;
		Employee e = new Employee();
		e.setTenantId(req.getTenantId());
		e.setEmployeeCode(req.getEmployeeCode());
		e.setFirstName(req.getFirstName());
		e.setLastName(req.getLastName());
		e.setEmail(req.getEmail());
		e.setPhone(req.getPhone());
		e.setDob(req.getDob());
		e.setJoinDate(req.getJoinDate());
		e.setManagerId(req.getManagerId());
		e.setJobTitle(req.getJobTitle());
		e.setDepartment(req.getDepartment());
		return e;
	}

	public static SalaryProfile toEntity(SalaryProfileRequest req) {
		if (req == null)
			return null;
		SalaryProfile s = new SalaryProfile();
		s.setTenantId(req.getTenantId());
		s.setEmployeeId(req.getEmployeeId());
		s.setEffectiveFrom(req.getEffectiveFrom());
		s.setEffectiveTo(req.getEffectiveTo());
		s.setComponents(req.getComponentsJson());
		return s;
	}

	public static SalaryProfileResponse toResponse(SalaryProfile s) {
		if (s == null)
			return null;
		SalaryProfileResponse r = new SalaryProfileResponse();
		r.setId(s.getId());
		r.setTenantId(s.getTenantId());
		r.setEmployeeId(s.getEmployeeId());
		r.setEffectiveFrom(s.getEffectiveFrom());
		r.setEffectiveTo(s.getEffectiveTo());
		r.setComponentsJson(s.getComponents());
		r.setCreatedAt(s.getCreatedAt());
		r.setUpdatedAt(s.getUpdatedAt());
		return r;
	}
}
