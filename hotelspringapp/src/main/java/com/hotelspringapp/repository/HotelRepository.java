package com.hotelspringapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.hotelspringapp.model.HotelModel;

@Repository
public interface HotelRepository extends JpaRepository<HotelModel, Long> {
}