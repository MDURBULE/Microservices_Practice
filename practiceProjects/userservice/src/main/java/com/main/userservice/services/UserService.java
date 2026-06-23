package com.main.userservice.services;

import java.util.List;

import com.main.userservice.entities.User;

public interface UserService {
    User addUser(User user);
    List<User> getAllUsers();
    User getUserById(String id);
    
}
