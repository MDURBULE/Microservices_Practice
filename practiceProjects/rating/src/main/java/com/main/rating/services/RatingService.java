package com.main.rating.services;

import java.util.List;

import com.main.rating.entities.Rating;

public interface RatingService {
    Rating addRating(Rating rating);
    List<Rating> getAllRatings();
    Rating getRatingById(String ratingId);
    List<Rating> getRatingsByUserId(String userId);
}
