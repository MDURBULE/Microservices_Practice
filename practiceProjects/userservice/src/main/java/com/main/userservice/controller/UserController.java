package com.main.userservice.controller;

import java.util.Arrays;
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
import org.springframework.web.client.RestTemplate;

import com.main.userservice.entities.Rating;
import com.main.userservice.entities.User;
import com.main.userservice.services.impl.UserServiceImpl;

@RestController
@RequestMapping("/api/user")
public class UserController {


    @Autowired
    private UserServiceImpl useriinServiceImpl;

    @Autowired
    private RestTemplate restTemplate;
    
    @PostMapping("/addUser")
    public ResponseEntity<User> addUser(@RequestBody User user){
        return ResponseEntity.of(Optional.of(this.useriinServiceImpl.addUser(user)));
    }

    @GetMapping("/getAllUsers")
    public ResponseEntity<List<User>> getAllUsers(){
        return ResponseEntity.of(Optional.of(this.useriinServiceImpl.getAllUsers()));
    }

    @GetMapping("/getUserById/{id}")
    public ResponseEntity<User> getUserById(@PathVariable("id")String id){
        User user = this.useriinServiceImpl.getUserById(id);

        ResponseEntity<Rating[]> response = restTemplate.getForEntity("http://RATING/api/rating/getRatinguserById/"+user.getId(), Rating[].class);
        Rating[] ratingsArray = response.getBody();
        user.setRatings(Arrays.asList(ratingsArray));
        return ResponseEntity.of(Optional.of(user));
    }
}
