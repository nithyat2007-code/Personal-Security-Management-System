package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.JobApplication;
import com.examly.springapp.repository.JobApplicationRepository;

@Service
public class JobApplicationServiceImpl implements JobApplicationService{
    @Autowired
    private JobApplicationRepository jobApplicationRepository;
    @Override
    public JobApplication addJobApplication(JobApplication jobApplication){
        return jobApplicationRepository.save(jobApplication);
    }
    @Override
    public List<JobApplication>findAllJobApplications(){
        return jobApplicationRepository.findAll();
    }
    @Override
    public JobApplication findById(Long jobApplicationId){
        return jobApplicationRepository.findById(jobApplicationId).orElse(null);
    }
    @Override
    public void deleteById(Long id) {
        jobApplicationRepository.deleteById(id);
    }

    
}