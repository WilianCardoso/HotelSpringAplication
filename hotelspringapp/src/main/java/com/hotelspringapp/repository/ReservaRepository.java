package com.hotelspringapp.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.hotelspringapp.model.ReservaModel;

@Repository
public interface ReservaRepository extends JpaRepository<ReservaModel, Long> {
    
    @Query("SELECT r FROM ReservaModel r WHERE r.hospede.idHospede = :idHospede AND r.hotel.idHotel = :idHotel")
    List<ReservaModel> findByHospedeAndHotel(@Param("idHospede") Long idHospede, @Param("idHotel") Long idHotel);

    List<ReservaModel> findByDataCheckInBetween(LocalDate startDate, LocalDate endDate);
}