package com.hotelspringapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.hotelspringapp.model.ReservaModel;

@Repository
public interface ReservaRepository extends JpaRepository<ReservaModel, Long> {
    
}