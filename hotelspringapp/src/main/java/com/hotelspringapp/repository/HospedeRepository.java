package com.hotelspringapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.hotelspringapp.model.HospedeModel;
import java.util.Optional;

@Repository
public interface HospedeRepository extends JpaRepository<HospedeModel, Long> {
    Optional<HospedeModel> findByCpf(String cpf);
}