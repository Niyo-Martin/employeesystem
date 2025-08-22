package com.employee.controller;

import com.employee.model.Employee;
import com.employee.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/employees")
public class EmployeeController {
    private final EmployeeService employeeService;

    @Autowired
    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping
    public String listEmployees(Model model) {
        model.addAttribute("employees", employeeService.getAllEmployees());
        return "employees";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("employee", new Employee());
        return "employee-form";
    }

    @PostMapping
    public String createEmployee(@Valid @ModelAttribute Employee employee, BindingResult result, Model model) {
        if (result.hasErrors()) {
            return "employee-form";
        }
        employeeService.createEmployee(employee);
        return "redirect:/employees";
    }

    @GetMapping("/edit/{id}")
    public String showUpdateForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        return employeeService.getEmployeeById(id)
                .map(emp -> {
                    model.addAttribute("employee", emp);
                    return "employee-form";
                })
                .orElseGet(() -> {
                    redirectAttributes.addFlashAttribute("error", "Employee not found");
                    return "redirect:/employees";
                });
    }

    @PostMapping("/update")
    public String updateEmployee(@Valid @ModelAttribute Employee employee, BindingResult result, RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "employee-form";
        }
        try {
            employeeService.updateEmployee(employee);
            return "redirect:/employees";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Failed to update employee");
            return "redirect:/employees";
        }
    }

    @PostMapping("/delete/{id}")
    public String deleteEmployee(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            employeeService.deleteEmployee(id, "Deleted by user");
            return "redirect:/employees";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Failed to delete employee");
            return "redirect:/employees";
        }
    }

    @GetMapping("/search")
    public String searchEmployeeById(@RequestParam Long id, Model model, RedirectAttributes redirectAttributes) {
        return employeeService.getEmployeeById(id)
                .map(emp -> {
                    model.addAttribute("employees", java.util.List.of(emp));
                    return "employees";
                })
                .orElseGet(() -> {
                    redirectAttributes.addFlashAttribute("error", "Employee not found");
                    return "redirect:/employees";
                });
    }
}