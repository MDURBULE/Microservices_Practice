package com.main.hotel.repositoties;

import org.springframework.data.jpa.repository.JpaRepository;

import com.main.hotel.entities.Hotel;

public interface HotelRepo extends JpaRepository<Hotel,String>{
    
}
