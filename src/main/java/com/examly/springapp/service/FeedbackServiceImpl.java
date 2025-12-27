package com.examly.springapp.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.examly.springapp.model.Feedback;
import com.examly.springapp.repository.FeedbackRepo;

@Service
@Transactional
public class FeedbackServiceImpl implements FeedbackService {

    private final FeedbackRepo feedbackRepo;

    public FeedbackServiceImpl(FeedbackRepo feedbackRepo) {
        this.feedbackRepo = feedbackRepo;
    }

    @Override
    public Feedback createFeedback(Feedback feedback) {
        return feedbackRepo.save(feedback);
    }

    @Override
    public Feedback updateFeedback(long id, Feedback feedback) {
        Feedback existing = feedbackRepo.findById(id);
        if (existing == null) return null;

        existing.setRating(feedback.getRating());
        existing.setComment(feedback.getComment());
        existing.setUserId(feedback.getUserId());
        existing.setProductId(feedback.getProductId());

        return feedbackRepo.save(existing);
    }

    @Override
    public List<Feedback> getAllFeedbacks() {
        return feedbackRepo.findAll();
    }

    @Override
    public Feedback getFeedbackById(long id) {
        return feedbackRepo.findById(id);
    }

    @Override
    public boolean deleteFeedback(long id) {
        if (feedbackRepo.existsById(id)) {
            feedbackRepo.deleteById(id);
            return true;
        }
        return false;
    }
}
