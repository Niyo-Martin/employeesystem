package com.employee.controller;
import java.util.List;

import com.employee.model.Project;
import com.employee.service.ProjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/projects")
public class ProjectController {
    private final ProjectService projectService;

    @Autowired
    public ProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }

    @GetMapping
    public String listProjects(Model model) {
        model.addAttribute("projects", projectService.getAllProjects());
        return "projects";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("project", new Project());
        return "project-form";
    }

    @PostMapping
    public String createProject(@ModelAttribute Project project, RedirectAttributes redirectAttributes) {
        try {
            projectService.createProject(project);
            redirectAttributes.addFlashAttribute("success", "Project created successfully");
            return "redirect:/projects";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Failed to create project");
            return "redirect:/projects";
        }
    }

    @GetMapping("/edit/{id}")
    public String showUpdateForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        return projectService.getProjectById(id)
                .map(proj -> {
                    model.addAttribute("project", proj);
                    return "project-form";
                })
                .orElseGet(() -> {
                    redirectAttributes.addFlashAttribute("error", "Project not found");
                    return "redirect:/projects";
                });
    }

    @PostMapping("/update")
    public String updateProject(@ModelAttribute Project project, RedirectAttributes redirectAttributes) {
        try {
            projectService.updateProject(project);
            redirectAttributes.addFlashAttribute("success", "Project updated successfully");
            return "redirect:/projects";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Failed to update project");
            return "redirect:/projects";
        }
    }

    @PostMapping("/delete/{id}")
    public String deleteProject(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            projectService.deleteProject(id);
            redirectAttributes.addFlashAttribute("success", "Project deleted successfully");
            return "redirect:/projects";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Failed to delete project");
            return "redirect:/projects";
        }
    }

    @GetMapping("/search")
    public String searchProjectById(@RequestParam Long id, Model model, RedirectAttributes redirectAttributes) {
        return projectService.getProjectById(id)
                .map(proj -> {
                    model.addAttribute("projects", List.of(proj));
                    return "projects";
                })
                .orElseGet(() -> {
                    redirectAttributes.addFlashAttribute("error", "Project not found");
                    return "redirect:/projects";
                });
    }
}