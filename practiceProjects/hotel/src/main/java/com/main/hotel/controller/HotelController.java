package com.main.hotel.controller;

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

import com.main.hotel.entities.Hotel;
import com.main.hotel.services.Impl.HotelServiceImpl;

@RestController
@RequestMapping("/api/hotel")
public class HotelController {

    @Autowired
    private HotelServiceImpl hotelServiceImpl;

    @PostMapping("/addHotel")
    private ResponseEntity<Hotel> addHotel(@RequestBody Hotel hotel){
        return ResponseEntity.of(Optional.of(this.hotelServiceImpl.addHotel(hotel)));
    }

    @GetMapping("/getAllHotels")
    private ResponseEntity<List<Hotel>> getAllHotels(){
        return ResponseEntity.of(Optional.of(this.hotelServiceImpl.getAllHotels()));
    }

    @GetMapping("/getHotelById/{hotelId}")
    private ResponseEntity<Hotel> getHotelById(@PathVariable("hotelId")String hotelId){
        return ResponseEntity.of(Optional.of(this.hotelServiceImpl.getHotelById(hotelId)));
    }
}
