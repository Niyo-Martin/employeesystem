package com.employee.service;

import com.employee.model.Department;
import com.employee.repository.DepartmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DepartmentService {
    private final DepartmentRepository departmentRepository;

    @Autowired
    public DepartmentService(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }

    public List<Department> getAllDepartments() {
        return departmentRepository.findAll();
    }

    public Optional<Department> getDepartmentById(Long id) {
        return departmentRepository.findById(id);
    }

    public Department createDepartment(Department department) {
        return departmentRepository.save(department);
    }

    public int updateDepartment(Department department) {
        if (departmentRepository.existsById(department.getId())) {
            departmentRepository.save(department);
            return 1; // Success
        }
        return 0; // No update
    }

    public void deleteDepartment(Long id, String reason) {
        // Soft delete not applicable here, assuming direct deletion matches Swing behavior
        departmentRepository.deleteById(id);
    }
}