package com.employee.controller;
import java.util.List;

import com.employee.model.Department;
import com.employee.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/departments")
public class DepartmentController {
    private final DepartmentService departmentService;

    @Autowired
    public DepartmentController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }

    @GetMapping
    public String listDepartments(Model model) {
        model.addAttribute("departments", departmentService.getAllDepartments());
        return "departments";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("department", new Department());
        return "department-form";
    }

    @PostMapping
    public String createDepartment(@ModelAttribute Department department, RedirectAttributes redirectAttributes) {
        try {
            departmentService.createDepartment(department);
            redirectAttributes.addFlashAttribute("success", "Department created successfully");
            return "redirect:/departments";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Failed to create department");
            return "redirect:/departments";
        }
    }

    @GetMapping("/edit/{id}")
    public String showUpdateForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        return departmentService.getDepartmentById(id)
                .map(dept -> {
                    model.addAttribute("department", dept);
                    return "department-form";
                })
                .orElseGet(() -> {
                    redirectAttributes.addFlashAttribute("error", "Department not found");
                    return "redirect:/departments";
                });
    }

    @PostMapping("/update")
    public String updateDepartment(@ModelAttribute Department department, RedirectAttributes redirectAttributes) {
        try {
            departmentService.updateDepartment(department);
            redirectAttributes.addFlashAttribute("success", "Department updated successfully");
            return "redirect:/departments";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Failed to update department");
            return "redirect:/departments";
        }
    }

    @PostMapping("/delete/{id}")
    public String deleteDepartment(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            departmentService.deleteDepartment(id, "Deleted by user");
            redirectAttributes.addFlashAttribute("success", "Department deleted successfully");
            return "redirect:/departments";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Failed to delete department");
            return "redirect:/departments";
        }
    }

    @GetMapping("/search")
    public String searchDepartmentById(@RequestParam Long id, Model model, RedirectAttributes redirectAttributes) {
        return departmentService.getDepartmentById(id)
                .map(dept -> {
                    model.addAttribute("departments", List.of(dept));
                    return "departments";
                })
                .orElseGet(() -> {
                    redirectAttributes.addFlashAttribute("error", "Department not found");
                    return "redirect:/departments";
                });
    }
}