package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.InterviewFeedback;
import com.examly.springapp.repository.InterviewFeedbackRepository;

@Service
public class InterviewFeedbackServiceImpl implements InterviewFeedbackService{
    @Autowired
    private InterviewFeedbackRepository interviewFeedbackRepository;
    @Override
    public InterviewFeedback addInterviewFeedback(InterviewFeedback interviewFeedback){
        return interviewFeedbackRepository.save(interviewFeedback);
    }
    @Override
    public List<InterviewFeedback> getAllInterviewFeedbacks(){
        return interviewFeedbackRepository.findAll();
    }
    @Override
    public InterviewFeedback getInterviewFeedbackById(Long id){
        return interviewFeedbackRepository.findById(id).orElse(null);
    }
    @Override
    public InterviewFeedback updateInterviewFeedback(Long id, InterviewFeedback interviewFeedback) {
    InterviewFeedback existing = interviewFeedbackRepository.findById(id).orElse(null);
    if (existing == null) {
        return null;
    }

    if (interviewFeedback.getContent() != null) {
        existing.setContent(interviewFeedback.getContent());
    }
    if (interviewFeedback.getIsInternal() != null) {
        existing.setIsInternal(interviewFeedback.getIsInternal());
    }
    if (interviewFeedback.getInterviewRound() != null) {
        existing.setInterviewRound(interviewFeedback.getInterviewRound());
    }

    return interviewFeedbackRepository.save(existing);
}

    @Override
    public void deleteById(Long id){
        interviewFeedbackRepository.deleteById(id);
    }
    @Override
    public List<InterviewFeedback> getFeedbacksByApplicationId(Long applicationId) {
        return interviewFeedbackRepository.findByJobApplicationApplicationId(applicationId);
    }
}
