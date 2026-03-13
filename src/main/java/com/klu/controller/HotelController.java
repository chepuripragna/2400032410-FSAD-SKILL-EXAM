package com.klu.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.klu.model.HotelEntity;
import com.klu.service.HotelService;

@RestController
@RequestMapping("/hotel")
public class HotelController 
{
    @Autowired
    private HotelService hotelService;

    @PostMapping("/add")
    public HotelEntity addHotel(@RequestBody HotelEntity hotel)
    {
        return hotelService.addHotel(hotel);
    }

    @PutMapping("/update")
    public HotelEntity updateHotel(@RequestBody HotelEntity hotel)
    {
        return hotelService.updateHotel(hotel);
    }
}