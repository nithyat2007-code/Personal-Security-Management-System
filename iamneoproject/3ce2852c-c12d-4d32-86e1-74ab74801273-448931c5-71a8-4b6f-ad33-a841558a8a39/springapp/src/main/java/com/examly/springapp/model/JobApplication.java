package com.examly.springapp.model;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class JobApplication {
    @Id
    @GeneratedValue
    private long applicationId;
    private String coverLetter;
    private String resumeUrl;
    private String status;
    private String priority;
    private LocalDateTime applicationDate;
    @ManyToOne
    private User candidate;
    @ManyToOne
    private JobPosition jobPosition;
    public long getApplicationId() {
        return applicationId;
    }
    public void setApplicationId(long applicationId) {
        this.applicationId = applicationId;
    }
    public String getCoverLetter() {
        return coverLetter;
    }
    public void setCoverLetter(String coverLetter) {
        this.coverLetter = coverLetter;
    }
    public String getResumeUrl() {
        return resumeUrl;
    }
    public void setResumeUrl(String resumeUrl) {
        this.resumeUrl = resumeUrl;
    }
    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }
    public String getPriority() {
        return priority;
    }
    public void setPriority(String priority) {
        this.priority = priority;
    }
    public User getcandidate() {
        return candidate;
    }
    public void setcandidate(User candidate) {
        this.candidate = candidate;
    }
    public JobPosition getJobPosition() {
        return jobPosition;
    }
    public void setJobPosition(JobPosition jobPosition) {
        this.jobPosition = jobPosition;
    }
    
    public LocalDateTime getApplicationDate() {
        return applicationDate;
    }
    public void setApplicationDate(LocalDateTime applicationDate) {
        this.applicationDate = applicationDate;
    }
    public JobApplication(String coverLetter, String resumeUrl, String status,String priority,LocalDateTime applicationDate, User candidate,JobPosition jobPosition) {
        this.coverLetter = coverLetter;
        this.resumeUrl = resumeUrl;
        this.status = status;
        this.priority=priority;
        this.applicationDate=applicationDate;
        this.candidate=candidate;
        this.jobPosition = jobPosition;
    }
    public JobApplication() 
    {

    }
    
}

