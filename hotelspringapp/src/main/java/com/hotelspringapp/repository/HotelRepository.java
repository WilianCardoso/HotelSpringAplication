package com.hotelspringapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.hotelspringapp.model.Hotel;

public interface HotelRepository extends JpaRepository<Hotel, Long> {
}