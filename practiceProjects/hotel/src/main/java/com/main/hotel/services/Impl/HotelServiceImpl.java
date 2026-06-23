package com.main.hotel.services.Impl;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.main.hotel.entities.Hotel;
import com.main.hotel.repositoties.HotelRepo;
import com.main.hotel.services.HotelService;

@Service
public class HotelServiceImpl implements HotelService{
    
    @Autowired
    private HotelRepo hotelRepo;

    @Override
    public Hotel addHotel(Hotel hotel) {
        String id = UUID.randomUUID().toString();
        hotel.setId(id);
        return this.hotelRepo.save(hotel);
    }

    @Override
    public List<Hotel> getAllHotels() {
        return this.hotelRepo.findAll();
    }

    @Override
    public Hotel getHotelById(String id) {
        return this.hotelRepo.findById(id).get();
    }
 
}
