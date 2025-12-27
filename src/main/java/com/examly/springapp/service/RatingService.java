package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.Rating;

public interface RatingService {

    Rating createRating(Rating rating);

    Rating updateRating(long id, Rating rating);

    List<Rating> getAllRatings();

    Rating getRatingById(long id);

    boolean deleteRating(long id);
}
