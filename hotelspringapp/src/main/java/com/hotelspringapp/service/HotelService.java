package com.hotelspringapp.service;

import com.hotelspringapp.repository.HotelRepository;
import com.hotelspringapp.model.HotelModel;
import com.hotelspringapp.model.ReservaModel;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class HotelService {

    @Autowired
    private HotelRepository hotelRepository;

    // Listar todos os hotéis
    public List<HotelModel> listarHoteis() {
        return hotelRepository.findAll();
    }

    // Buscar um hotel por ID
    public Optional<HotelModel> buscarHotelPorId(Long id) {
        return hotelRepository.findById(id);
    }

    // Adicionar uma reserva a um hotel
    public HotelModel adicionarReservaAoHotel(Long id, ReservaModel reserva) {
        Optional<HotelModel> hotelOptional = hotelRepository.findById(id);
        if (hotelOptional.isPresent()) {
            HotelModel hotel = hotelOptional.get();
            hotel.adicionarReserva(reserva);
            return hotelRepository.save(hotel);
        } else {
            throw new RuntimeException("Hotel não encontrado com o ID: " + id);
        }
    }
}
