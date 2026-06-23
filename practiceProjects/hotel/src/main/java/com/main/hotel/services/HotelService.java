package com.main.hotel.services;

import java.util.List;

import com.main.hotel.entities.Hotel;

public interface HotelService {
    Hotel addHotel(Hotel hotel);
    List<Hotel> getAllHotels();
    Hotel getHotelById(String id);
}
