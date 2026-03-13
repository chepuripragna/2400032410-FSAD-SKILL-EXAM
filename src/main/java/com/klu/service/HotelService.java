package com.klu.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klu.model.HotelEntity;
import com.klu.repository.HotelRepository;

@Service
public class HotelService 
{
    @Autowired
    private HotelRepository hotelRepository;

    public HotelEntity addHotel(HotelEntity hotel)
    {
        return hotelRepository.save(hotel);
    }

    public HotelEntity updateHotel(HotelEntity hotel)
    {
        return hotelRepository.save(hotel);
    }
}