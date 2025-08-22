package com.employee.service;

import com.employee.model.JobTitle;
import com.employee.repository.JobTitleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class JobTitleService {
    private final JobTitleRepository jobTitleRepository;

    @Autowired
    public JobTitleService(JobTitleRepository jobTitleRepository) {
        this.jobTitleRepository = jobTitleRepository;
    }

    public List<JobTitle> getAllJobTitles() {
        return jobTitleRepository.findAll();
    }

    public Optional<JobTitle> getJobTitleById(Long id) {
        return jobTitleRepository.findById(id);
    }

    public JobTitle createJobTitle(JobTitle jobTitle) {
        return jobTitleRepository.save(jobTitle);
    }

    public int updateJobTitle(JobTitle jobTitle) {
        if (jobTitleRepository.existsById(jobTitle.getId())) {
            jobTitleRepository.save(jobTitle);
            return 1; // Success
        }
        return 0; // No update
    }

    public void deleteJobTitle(Long id) {
        jobTitleRepository.deleteById(id);
    }
}