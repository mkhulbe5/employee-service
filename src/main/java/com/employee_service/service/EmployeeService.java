package com.employee_service.service;


import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.employee_service.entities.Employee;
import com.employee_service.exceptions.EmployeeNotFoundException;
import com.employee_service.mapper.EmployeeMapper;
import com.employee_service.payloads.EmployeeRequest;
import com.employee_service.repo.EmployeeRepository;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
@Transactional
public class EmployeeService {

    private final EmployeeRepository repo;

    public EmployeeService(EmployeeRepository repo) {
        this.repo = repo;
    }

    public Employee create(EmployeeRequest req) {
        Employee e = EmployeeMapper.toEntity(req);
        e.setCreatedAt(LocalDateTime.now());
        e.setUpdatedAt(LocalDateTime.now());
        return repo.save(e);
    }

    public Page<Employee> list(String tenantId, int page, int size, String sortBy) {
        Pageable p = PageRequest.of(page, size, Sort.by(sortBy == null ? "createdAt" : sortBy).descending());
        return repo.findByTenantId(tenantId, p);
    }

    public Employee getByIdAndTenant(String id, String tenantId) {
        Optional<Employee> opt = repo.findById(id);
        if (!opt.isPresent() || !opt.get().getTenantId().equals(tenantId)) {
            throw new EmployeeNotFoundException("Employee not found for id: " + id);
        }
        return opt.get();
    }

    public Employee update(String id, String tenantId, EmployeeRequest req) {
        Employee e = getByIdAndTenant(id, tenantId);
        if (req.getEmployeeCode() != null) e.setEmployeeCode(req.getEmployeeCode());
        if (req.getFirstName() != null) e.setFirstName(req.getFirstName());
        if (req.getLastName() != null) e.setLastName(req.getLastName());
        if (req.getEmail() != null) e.setEmail(req.getEmail());
        if (req.getPhone() != null) e.setPhone(req.getPhone());
        if (req.getDob() != null) e.setDob(req.getDob());
        if (req.getJoinDate() != null) e.setJoinDate(req.getJoinDate());
        if (req.getManagerId() != null) e.setManagerId(req.getManagerId());
        if (req.getJobTitle() != null) e.setJobTitle(req.getJobTitle());
        if (req.getDepartment() != null) e.setDepartment(req.getDepartment());
        e.setUpdatedAt(LocalDateTime.now());
        return repo.save(e);
    }

    public void delete(String id, String tenantId) {
        Employee e = getByIdAndTenant(id, tenantId);
        // soft delete: mark status as INACTIVE
        e.setStatus("INACTIVE");
        e.setUpdatedAt(LocalDateTime.now());
        repo.save(e);
    }

    public Page<Employee> searchByName(String tenantId, String query, int page, int size) {
        Pageable p = PageRequest.of(page, size, Sort.by("createdAt").descending());
        // Search by firstName OR lastName; repository has complex signature
        return repo.findByTenantIdAndFirstNameContainingIgnoreCaseOrTenantIdAndLastNameContainingIgnoreCase(
                tenantId, query, tenantId, query, p);
    }
}

