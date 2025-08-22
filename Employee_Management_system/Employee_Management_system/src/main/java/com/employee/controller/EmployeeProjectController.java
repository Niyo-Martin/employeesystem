package com.employee.controller;

import com.employee.model.EmployeeProject;
import com.employee.service.EmployeeProjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
        import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/employee-projects")
public class EmployeeProjectController {
    private final EmployeeProjectService employeeProjectService;

    @Autowired
    public EmployeeProjectController(EmployeeProjectService employeeProjectService) {
        this.employeeProjectService = employeeProjectService;
    }

    @GetMapping
    public String listAssignments(Model model) {
        model.addAttribute("assignments", employeeProjectService.getAllAssignments());
        return "employee-projects";
    }

    @GetMapping("/new")
    public String showAssignForm(Model model) {
        model.addAttribute("assignment", new EmployeeProject());
        return "employeeproject-form";
    }

    @PostMapping
    public String assignEmployeeToProject(@Valid @ModelAttribute EmployeeProject assignment, BindingResult result, Model model, RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "employeeproject-form";
        }
        try {
            employeeProjectService.assignEmployeeToProject(assignment.getEmployeeId(), assignment.getProjectId());
            return "redirect:/employee-projects";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Failed to assign employee to project");
            return "redirect:/employee-projects";
        }
    }

    @PostMapping("/delete/{employeeId}/{projectId}")
    public String deleteAssignment(@PathVariable Long employeeId, @PathVariable Long projectId, RedirectAttributes redirectAttributes) {
        try {
            employeeProjectService.deleteAssignment(employeeId, projectId);
            return "redirect:/employee-projects";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Failed to delete assignment");
            return "redirect:/employee-projects";
        }
    }
}