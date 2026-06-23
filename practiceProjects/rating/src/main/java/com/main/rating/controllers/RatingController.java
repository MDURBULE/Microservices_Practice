package com.main.rating.controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.main.rating.entities.Rating;
import com.main.rating.services.Impl.RatingServiceImpl;

@RestController
@RequestMapping("/api/rating")
public class RatingController {
    
    @Autowired
    private RatingServiceImpl ratingServiceImpl;

    @PostMapping("/addRating")
    public ResponseEntity<Rating> addRating(@RequestBody Rating rating){
        return ResponseEntity.of(Optional.of(this.ratingServiceImpl.addRating(rating)));
    }

    @GetMapping("/getAllRatings")
    public ResponseEntity<List<Rating>> getAllRatings(){
        return ResponseEntity.of(Optional.of(this.ratingServiceImpl.getAllRatings()));
    }

    @GetMapping("/getRatingById/{ratingId}")
    public ResponseEntity<Rating> getRatingById(@PathVariable("ratingId")String ratingId){
        return ResponseEntity.of(Optional.of(this.ratingServiceImpl.getRatingById(ratingId)));
    }

    @GetMapping("/getRatinguserById/{userId}")
    public ResponseEntity<List<Rating>> getRatingByUserId(@PathVariable("userId")String userId){
        return ResponseEntity.of(Optional.of(this.ratingServiceImpl.getRatingsByUserId(userId)));
    }

}
