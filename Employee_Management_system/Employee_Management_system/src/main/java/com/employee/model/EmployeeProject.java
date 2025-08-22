package com.employee.model;

import jakarta.persistence.*;

@Entity
@IdClass(EmployeeProject.EmployeeProjectId.class)
public class EmployeeProject {
    @Id
    @Column(name = "employee_id")
    private Long employeeId;

    @Id
    @Column(name = "project_id")
    private Long projectId;

    // Constructors
    public EmployeeProject() {}

    public EmployeeProject(Long employeeId, Long projectId) {
        this.employeeId = employeeId;
        this.projectId = projectId;
    }

    // Getters and Setters
    public Long getEmployeeId() { return employeeId; }
    public void setEmployeeId(Long employeeId) { this.employeeId = employeeId; }
    public Long getProjectId() { return projectId; }
    public void setProjectId(Long projectId) { this.projectId = projectId; }

    // Inner class for composite key
    @Embeddable
    public static class EmployeeProjectId implements java.io.Serializable {
        private Long employeeId;
        private Long projectId;

        public EmployeeProjectId() {}

        public EmployeeProjectId(Long employeeId, Long projectId) {
            this.employeeId = employeeId;
            this.projectId = projectId;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            EmployeeProjectId that = (EmployeeProjectId) o;
            return employeeId.equals(that.employeeId) && projectId.equals(that.projectId);
        }

        @Override
        public int hashCode() {
            return 31 * employeeId.hashCode() + projectId.hashCode();
        }
    }
}