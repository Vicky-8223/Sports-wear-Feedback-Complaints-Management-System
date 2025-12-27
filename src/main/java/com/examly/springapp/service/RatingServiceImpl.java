package com.examly.springapp.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.examly.springapp.model.Rating;
import com.examly.springapp.repository.RatingRepo;

@Service
@Transactional
public class RatingServiceImpl implements RatingService {

    private final RatingRepo ratingRepo;

    public RatingServiceImpl(RatingRepo ratingRepo) {
        this.ratingRepo = ratingRepo;
    }

    @Override
    public Rating createRating(Rating rating) {
        return ratingRepo.save(rating);
    }

    @Override
    public Rating updateRating(long id, Rating rating) {
        Rating existing = ratingRepo.findById(id);
        if (existing == null) return null;

        existing.setScore(rating.getScore());
        existing.setUserId(rating.getUserId());
        existing.setProductId(rating.getProductId());

        return ratingRepo.save(existing);
    }

    @Override
    public List<Rating> getAllRatings() {
        return ratingRepo.findAll();
    }

    @Override
    public Rating getRatingById(long id) {
        return ratingRepo.findById(id);
    }

    @Override
    public boolean deleteRating(long id) {
        if (ratingRepo.existsById(id)) {
            ratingRepo.deleteById(id);
            return true;
        }
        return false;
    }
}
