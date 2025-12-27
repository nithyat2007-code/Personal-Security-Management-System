package com.examly.springapp.service;

import java.util.List;


import com.examly.springapp.model.InterviewFeedback;

public interface InterviewFeedbackService {
    InterviewFeedback addInterviewFeedback(InterviewFeedback interviewFeedback);
    List<InterviewFeedback> getAllInterviewFeedbacks();
    InterviewFeedback getInterviewFeedbackById(Long id);
    InterviewFeedback updateInterviewFeedback(Long id,InterviewFeedback interviewFeedback);
    void deleteById(Long id);
    List<InterviewFeedback> getFeedbacksByApplicationId(Long applicationId);
}
    