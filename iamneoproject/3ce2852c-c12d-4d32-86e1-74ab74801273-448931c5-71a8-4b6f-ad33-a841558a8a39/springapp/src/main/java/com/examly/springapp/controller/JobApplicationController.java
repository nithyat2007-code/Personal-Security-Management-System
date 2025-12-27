package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.InterviewFeedback;
import com.examly.springapp.model.JobApplication;
import com.examly.springapp.service.InterviewFeedbackService;
import com.examly.springapp.service.JobApplicationService;

@RestController
@RequestMapping("/api/job-applications")
public class JobApplicationController {

    @Autowired
    private JobApplicationService jobApplicationService;

    @Autowired
    private InterviewFeedbackService interviewFeedbackService;
    @PostMapping 
    public ResponseEntity<JobApplication> addJobApplication(@RequestBody(required = false) JobApplication jobApplication) {
        if (jobApplication == null) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
        JobApplication saved = jobApplicationService.addJobApplication(jobApplication);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<JobApplication>> getAllJobApplications() {
        List<JobApplication> list = jobApplicationService.findAllJobApplications();
        if (list.isEmpty()) {
            return new  ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(list,HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<String> getJobApplicationById(@PathVariable Long id) {
        JobApplication app = jobApplicationService.findById(id);
        if (app == null) {
            return new ResponseEntity<>("Job application not found", HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>("Job application found",HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<JobApplication> updateJobApplication(@PathVariable Long id,@RequestBody JobApplication jobApplication) 
    {
        JobApplication existing = jobApplicationService.findById(id);
        if (existing == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        existing.setCoverLetter(jobApplication.getCoverLetter());
        existing.setResumeUrl(jobApplication.getResumeUrl());
        existing.setStatus(jobApplication.getStatus());
        existing.setPriority(jobApplication.getPriority());
        JobApplication updated = jobApplicationService.addJobApplication(existing);
        return new ResponseEntity<>(updated, HttpStatus.OK);
    }   

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteJobApplication(@PathVariable Long id) {
        jobApplicationService.deleteById(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @GetMapping("/jobapplications/{id}/feedbacks")
    public ResponseEntity<List<InterviewFeedback>> getFeedbacksByJobApplication(
        @PathVariable Long id) {

    List<InterviewFeedback> feedbacks =
            interviewFeedbackService.getFeedbacksByApplicationId(id);

    return ResponseEntity.ok(feedbacks);
}

}

