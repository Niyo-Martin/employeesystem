package com.employee.service;

import com.employee.model.EmployeeProject;
import com.employee.repository.EmployeeProjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeProjectService {
    private final EmployeeProjectRepository employeeProjectRepository;

    @Autowired
    public EmployeeProjectService(EmployeeProjectRepository employeeProjectRepository) {
        this.employeeProjectRepository = employeeProjectRepository;
    }

    public List<EmployeeProject> getAllAssignments() {
        return employeeProjectRepository.findAll();
    }

    public EmployeeProject assignEmployeeToProject(Long employeeId, Long projectId) {
        EmployeeProject assignment = new EmployeeProject(employeeId, projectId);
        return employeeProjectRepository.save(assignment);
    }

    public void deleteAssignment(Long employeeId, Long projectId) {
        employeeProjectRepository.deleteById(new EmployeeProject.EmployeeProjectId(employeeId, projectId));
    }
}