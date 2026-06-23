package com.main.userservice.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.main.userservice.entities.User;

public interface UserRepo extends JpaRepository<User,String>{
    
}
