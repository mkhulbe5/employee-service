package com.employee_service.controller;

import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.employee_service.entities.Employee;
import com.employee_service.entities.SalaryProfile;
import com.employee_service.mapper.EmployeeMapper;
import com.employee_service.payloads.EmployeeRequest;
import com.employee_service.payloads.EmployeeResponse;
import com.employee_service.payloads.SalaryProfileRequest;
import com.employee_service.payloads.SalaryProfileResponse;
import com.employee_service.service.EmployeeService;
import com.employee_service.service.SalaryProfileService;

import jakarta.validation.Valid;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/employees")
public class EmployeeController {

	private final EmployeeService employeeService;
	private final SalaryProfileService salaryService;

	public EmployeeController(EmployeeService employeeService, SalaryProfileService salaryService) {
		this.employeeService = employeeService;
		this.salaryService = salaryService;
	}

	@PostMapping
	public ResponseEntity<EmployeeResponse> create(@Valid @RequestBody EmployeeRequest request) {
		Employee created = employeeService.create(request);
		return ResponseEntity.ok(EmployeeMapper.toResponse(created));
	}

	@GetMapping
	public ResponseEntity<?> list(@RequestParam("tenantId") String tenantId,
			@RequestParam(value = "page", defaultValue = "0") int page,
			@RequestParam(value = "size", defaultValue = "20") int size,
			@RequestParam(value = "sortBy", required = false) String sortBy) {

		Page<Employee> p = employeeService.list(tenantId, page, size, sortBy);
		List<EmployeeResponse> body = p.getContent().stream().map(EmployeeMapper::toResponse)
				.collect(Collectors.toList());
		return ResponseEntity.ok().header("X-Total-Count", String.valueOf(p.getTotalElements())).body(body);
	}

	@GetMapping("/{id}")
	public ResponseEntity<EmployeeResponse> get(@PathVariable("id") String id,
			@RequestParam("tenantId") String tenantId) {
		Employee e = employeeService.getByIdAndTenant(id, tenantId);
		return ResponseEntity.ok(EmployeeMapper.toResponse(e));
	}

	@PutMapping("/{id}")
	public ResponseEntity<EmployeeResponse> update(@PathVariable("id") String id,
			@RequestParam("tenantId") String tenantId, @Valid @RequestBody EmployeeRequest request) {

		Employee updated = employeeService.update(id, tenantId, request);
		return ResponseEntity.ok(EmployeeMapper.toResponse(updated));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable("id") String id, @RequestParam("tenantId") String tenantId) {
		employeeService.delete(id, tenantId);
		return ResponseEntity.noContent().build();
	}

	@GetMapping("/search")
	public ResponseEntity<?> search(@RequestParam("tenantId") String tenantId, @RequestParam("q") String q,
			@RequestParam(value = "page", defaultValue = "0") int page,
			@RequestParam(value = "size", defaultValue = "20") int size) {

		Page<Employee> p = employeeService.searchByName(tenantId, q, page, size);
		List<EmployeeResponse> body = p.getContent().stream().map(EmployeeMapper::toResponse)
				.collect(Collectors.toList());
		return ResponseEntity.ok().header("X-Total-Count", String.valueOf(p.getTotalElements())).body(body);
	}

	@PostMapping("/{employeeId}/salary-profiles")
	public ResponseEntity<SalaryProfileResponse> createSalary(@PathVariable("employeeId") String employeeId,
			@Valid @RequestBody SalaryProfileRequest req) {

		req.setEmployeeId(employeeId);
		SalaryProfile s = salaryService.createProfile(req);
		return ResponseEntity.ok(EmployeeMapper.toResponse(s));
	}

	@GetMapping("/{employeeId}/salary-profiles")
	public ResponseEntity<List<SalaryProfileResponse>> listSalaries(@PathVariable("employeeId") String employeeId,
			@RequestParam("tenantId") String tenantId) {

		List<SalaryProfile> list = salaryService.listProfiles(tenantId, employeeId);
		List<SalaryProfileResponse> out = list.stream().map(EmployeeMapper::toResponse).collect(Collectors.toList());
		return ResponseEntity.ok(out);
	}
}
