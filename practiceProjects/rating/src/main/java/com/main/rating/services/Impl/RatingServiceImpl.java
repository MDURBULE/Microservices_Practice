package com.main.rating.services.Impl;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.main.rating.entities.Rating;
import com.main.rating.repositoties.RatingRepo;
import com.main.rating.services.RatingService;

@Service
public class RatingServiceImpl implements RatingService{

    @Autowired
    private RatingRepo ratingRepo;

    @Override
    public Rating addRating(Rating rating) {
        String id = UUID.randomUUID().toString();
        rating.setRatingId(id);
        return this.ratingRepo.save(rating);
    }

    @Override
    public List<Rating> getAllRatings() {
        return this.ratingRepo.findAll();
    }

    @Override
    public Rating getRatingById(String ratingId) {
        return this.ratingRepo.findById(ratingId).get();
    }

    @Override
    public List<Rating> getRatingsByUserId(String userId) {
        return this.ratingRepo.findByUserId(userId);
    }
    
}
