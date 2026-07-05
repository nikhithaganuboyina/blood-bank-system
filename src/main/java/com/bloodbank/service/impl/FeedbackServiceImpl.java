package com.bloodbank.service.impl;

import com.bloodbank.entity.Feedback;
import com.bloodbank.repository.FeedbackRepository;
import com.bloodbank.service.FeedbackService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FeedbackServiceImpl implements FeedbackService {

    @Autowired
    private FeedbackRepository feedbackRepository;

    @Override
    public Feedback createFeedback(Feedback feedback) {
        return feedbackRepository.save(feedback);
    }

    @Override
    public List<Feedback> getAllFeedback() {
        return feedbackRepository.findAll();
    }

    @Override
    public List<Feedback> getFeedbackByUser(Integer userId) {
        return feedbackRepository.findByUserId(userId);
    }
}
