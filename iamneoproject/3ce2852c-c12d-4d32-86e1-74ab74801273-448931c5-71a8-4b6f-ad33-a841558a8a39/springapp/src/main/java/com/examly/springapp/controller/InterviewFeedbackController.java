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

import com.examly.springapp.model.InterviewFeedback;
import com.examly.springapp.service.InterviewFeedbackService;


@RestController
@RequestMapping("/api/interview-feedbacks")
public class InterviewFeedbackController {
    @Autowired
    private InterviewFeedbackService interviewFeedbackService;
    @PostMapping
    public ResponseEntity<InterviewFeedback> addInterviewFeedback(@RequestBody InterviewFeedback interviewFeedback){
        InterviewFeedback save=interviewFeedbackService.addInterviewFeedback(interviewFeedback);
        return new ResponseEntity<>(save,HttpStatus.CREATED);
    }
    @GetMapping
    public ResponseEntity<List<InterviewFeedback>> getAllInterviewFeedbacks(){
        List<InterviewFeedback> list=interviewFeedbackService.getAllInterviewFeedbacks();
        return new ResponseEntity<>(list,HttpStatus.OK);

    }
    @GetMapping("/{id}")
    public ResponseEntity<InterviewFeedback> getInterviewFeedbackById(@PathVariable Long id){
        InterviewFeedback get=interviewFeedbackService.getInterviewFeedbackById(id);
        if(get!=null){
            return new ResponseEntity<>(get,HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    @PutMapping("/{id}")
    public ResponseEntity<InterviewFeedback> updateInterviewFeedback(@PathVariable Long id,@RequestBody InterviewFeedback interviewFeedback){
        InterviewFeedback update=interviewFeedbackService.updateInterviewFeedback(id, interviewFeedback);
        if(update!=null){
            return new ResponseEntity<>(update,HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<InterviewFeedback> deleteById(@PathVariable Long id){
        interviewFeedbackService.deleteById(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
    @GetMapping("/application/{applicationId}")
    public ResponseEntity<List<InterviewFeedback>> getFeedbacksByApplication(
            @PathVariable Long applicationId) {

        List<InterviewFeedback> feedbacks =
                interviewFeedbackService.getFeedbacksByApplicationId(applicationId);

        return new ResponseEntity<>(feedbacks, HttpStatus.OK);
    }
}