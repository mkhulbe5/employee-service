package com.employee_service.payloads;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;

public class SalaryProfileRequest {
	@NotBlank
	private String tenantId;
	@NotBlank
	private String employeeId;
	private LocalDate effectiveFrom;
	private LocalDate effectiveTo;
	private String componentsJson; // JSON string of salary components

	// getters/setters...
	public String getTenantId() {
		return tenantId;
	}

	public void setTenantId(String tenantId) {
		this.tenantId = tenantId;
	}

	public String getEmployeeId() {
		return employeeId;
	}

	public void setEmployeeId(String employeeId) {
		this.employeeId = employeeId;
	}

	public LocalDate getEffectiveFrom() {
		return effectiveFrom;
	}

	public void setEffectiveFrom(LocalDate effectiveFrom) {
		this.effectiveFrom = effectiveFrom;
	}

	public LocalDate getEffectiveTo() {
		return effectiveTo;
	}

	public void setEffectiveTo(LocalDate effectiveTo) {
		this.effectiveTo = effectiveTo;
	}

	public String getComponentsJson() {
		return componentsJson;
	}

	public void setComponentsJson(String componentsJson) {
		this.componentsJson = componentsJson;
	}
}
