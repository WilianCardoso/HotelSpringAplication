package com.hotelspringapp.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.hotelspringapp.model.ReservaModel;

@Repository
public interface ReservaRepository extends JpaRepository<ReservaModel, Long> {
    List<ReservaModel> findByHospedeIdAndHotelId(Long hospedeId, Long hotelId);

    List<ReservaModel> findByDataCheckInBetween(LocalDate startDate, LocalDate endDate);
}