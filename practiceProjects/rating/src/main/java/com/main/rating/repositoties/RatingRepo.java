package com.main.rating.repositoties;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.main.rating.entities.Rating;

public interface RatingRepo extends JpaRepository<Rating,String>{
    List<Rating> findByUserId(String userId);
}
