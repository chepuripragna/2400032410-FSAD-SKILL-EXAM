package com.klu.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.klu.model.HotelEntity;

public interface HotelRepository extends JpaRepository<HotelEntity, Integer>
{

}