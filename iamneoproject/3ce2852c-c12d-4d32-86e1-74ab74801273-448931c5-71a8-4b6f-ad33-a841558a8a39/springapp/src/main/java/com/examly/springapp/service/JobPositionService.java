package com.examly.springapp.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.JobPosition;
@Service
public interface JobPositionService {
    JobPosition addJobPosition(JobPosition jobPosition);
    List<JobPosition> getAllJobPositions();
    JobPosition getJobPositionById(Long id);
    JobPosition updateJobPosition(Long id,JobPosition jobPosition);
    List<JobPosition> searchJobPositions(String keyword);
    void deleteById(Long id);

}