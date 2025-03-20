package com.hotelspringapp.repository;

import com.hotelspringapp.repository.HotelRepository;
import com.hotelspringapp.model.HotelModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HotelRepository extends JpaRepository<HotelModel, Long> {
    
}
