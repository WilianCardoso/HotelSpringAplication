package com.hotelspringapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hotelspringapp.model.HospedeModel;

public interface HospedeRepository extends JpaRepository<HospedeModel, Long> {
}
