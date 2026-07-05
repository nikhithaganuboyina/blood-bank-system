package com.bloodbank.service;

import com.bloodbank.entity.Feedback;
import java.util.List;

public interface FeedbackService {
    Feedback createFeedback(Feedback feedback);
    List<Feedback> getAllFeedback();
    List<Feedback> getFeedbackByUser(Integer userId);
}
