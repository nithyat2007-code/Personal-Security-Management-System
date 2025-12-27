package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.JobPosition;
import com.examly.springapp.service.JobPositionService;

@RestController
@RequestMapping("/api/job-positions")
public class JobPositionController {
    @Autowired
    private JobPositionService jobPositionService;
    @PostMapping
    public ResponseEntity<JobPosition> addJobPosition(@RequestBody JobPosition jobPosition){
        JobPosition save = jobPositionService.addJobPosition(jobPosition);
        return new ResponseEntity<>(save,HttpStatus.CREATED);
    } 
    @GetMapping
    public ResponseEntity<List<JobPosition>> getAllJobPositions(){
        List<JobPosition> jobs =jobPositionService.getAllJobPositions();
        return new ResponseEntity<>(jobs,HttpStatus.OK);
    }
    @GetMapping("/{id}")
    public ResponseEntity<JobPosition> getJobPositionById(@PathVariable Long id){
        JobPosition job = jobPositionService.getJobPositionById(id);
        if(job == null){
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(job,HttpStatus.OK);
    }
    @PutMapping("/{id}")
    public ResponseEntity<JobPosition> updateJobPosition(@PathVariable Long id , @RequestBody JobPosition jobPosition){
        JobPosition updatedJob = jobPositionService.updateJobPosition(id, jobPosition);
        if(updatedJob == null){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
            return new ResponseEntity<>(updatedJob,HttpStatus.OK);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<JobPosition> deleteJobPosition(@PathVariable Long id) {
        jobPositionService.deleteById(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
    @GetMapping("/search/{keyword}")
    public ResponseEntity<List<JobPosition>> searchJobPositions(@PathVariable String keyword) {
        List<JobPosition> jobs = jobPositionService.searchJobPositions(keyword);
        return new ResponseEntity<>(jobs, HttpStatus.OK);
    }

}
