package com.employee.repository;

import com.employee.model.JobTitle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


public interface JobTitleRepository extends JpaRepository<JobTitle, Long> {

}