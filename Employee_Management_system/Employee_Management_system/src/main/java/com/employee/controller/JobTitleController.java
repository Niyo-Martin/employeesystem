package com.employee.controller;
import java.util.List;

import com.employee.model.JobTitle;
import com.employee.service.JobTitleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/jobtitles")
public class JobTitleController {
    private final JobTitleService jobTitleService;

    @Autowired
    public JobTitleController(JobTitleService jobTitleService) {
        this.jobTitleService = jobTitleService;
    }

    @GetMapping
    public String listJobTitles(Model model) {
        model.addAttribute("jobTitles", jobTitleService.getAllJobTitles());
        return "jobtitles";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("jobTitle", new JobTitle());
        return "jobtitle-form";
    }

    @PostMapping
    public String createJobTitle(@ModelAttribute JobTitle jobTitle, RedirectAttributes redirectAttributes) {
        try {
            jobTitleService.createJobTitle(jobTitle);
            redirectAttributes.addFlashAttribute("success", "Job title created successfully");
            return "redirect:/jobtitles";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Failed to create job title");
            return "redirect:/jobtitles";
        }
    }

    @GetMapping("/edit/{id}")
    public String showUpdateForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        return jobTitleService.getJobTitleById(id)
                .map(jt -> {
                    model.addAttribute("jobTitle", jt);
                    return "jobtitle-form";
                })
                .orElseGet(() -> {
                    redirectAttributes.addFlashAttribute("error", "Job title not found");
                    return "redirect:/jobtitles";
                });
    }

    @PostMapping("/update")
    public String updateJobTitle(@ModelAttribute JobTitle jobTitle, RedirectAttributes redirectAttributes) {
        try {
            jobTitleService.updateJobTitle(jobTitle);
            redirectAttributes.addFlashAttribute("success", "Job title updated successfully");
            return "redirect:/jobtitles";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Failed to update job title");
            return "redirect:/jobtitles";
        }
    }

    @PostMapping("/delete/{id}")
    public String deleteJobTitle(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            jobTitleService.deleteJobTitle(id);
            redirectAttributes.addFlashAttribute("success", "Job title deleted successfully");
            return "redirect:/jobtitles";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Failed to delete job title");
            return "redirect:/jobtitles";
        }
    }

    @GetMapping("/search")
    public String searchJobTitleById(@RequestParam Long id, Model model, RedirectAttributes redirectAttributes) {
        return jobTitleService.getJobTitleById(id)
                .map(jt -> {
                    model.addAttribute("jobTitles", List.of(jt));
                    return "jobtitles";
                })
                .orElseGet(() -> {
                    redirectAttributes.addFlashAttribute("error", "Job title not found");
                    return "redirect:/jobtitles";
                });
    }
}
