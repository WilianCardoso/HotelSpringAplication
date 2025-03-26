package com.hotelspringapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.hotelspringapp.model.Hospede;

public interface HospedeRepository extends JpaRepository<Hospede, Long> {
}