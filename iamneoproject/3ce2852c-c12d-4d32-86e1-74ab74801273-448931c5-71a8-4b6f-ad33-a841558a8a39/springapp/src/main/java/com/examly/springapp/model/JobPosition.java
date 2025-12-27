package com.examly.springapp.model;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class JobPosition {
    @Id
    @GeneratedValue
    private Long positionId;
    private String positionTitle;
    private String description;
    private String location;
    private String experienceRequired;
    private Integer openings;
    @ManyToOne
    private Department department;
    public Long getPositionId() {
        return positionId;
    }
    public void setPositionId(Long positionId) {
        this.positionId = positionId;
    }
    public String getPositionTitle() {
        return positionTitle;
    }
    public void setPositionTitle(String positionTitle) {
        this.positionTitle = positionTitle;
    }
    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public String getLocation() {
        return location;
    }
    public void setLocation(String location) {
        this.location = location;
    }
    public String getExperienceRequired() {
        return experienceRequired;
    }
    public void setExperienceRequired(String experienceRequired) {
        this.experienceRequired = experienceRequired;
    }
    public Integer getOpenings() {
        return openings;
    }
    public void setOpenings(Integer openings) {
        this.openings = openings;
    }
    public Department getDepartment() {
        return department;
    }
    public void setDepartment(Department department) {
        this.department = department;
    }
    public JobPosition(String positionTitle, String description, String location, String experienceRequired,
            Integer openings, Department department) {
        this.positionTitle = positionTitle;
        this.description = description;
        this.location = location;
        this.experienceRequired = experienceRequired;
        this.openings = openings;
        this.department = department;
    }
    public JobPosition() {
    }
    
}