package com.examly.springapp.service;

import java.util.List;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.JobApplication;

@Service
public interface JobApplicationService {
    JobApplication addJobApplication(JobApplication jobApplication);
    List<JobApplication>findAllJobApplications();
    JobApplication findById(Long jobApplicationId);
    void deleteById(Long id) ;
}
