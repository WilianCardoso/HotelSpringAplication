package com.hotelspringapp.service;

import com.hotelspringapp.exception.RecursoNaoEncontradoException;
import com.hotelspringapp.model.HotelModel;
import com.hotelspringapp.model.ReservaModel;
import com.hotelspringapp.repository.HotelRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class HotelService {

    private final HotelRepository hotelRepository;

    public List<HotelModel> listarHoteis() {
        return hotelRepository.findAll();
    }

    public HotelModel buscarHotelPorId(Long id) {
        return hotelRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Hotel não encontrado com ID: " + id));
    }

    @Transactional
    public HotelModel adicionarReservaAoHotel(Long id, ReservaModel reserva) {
        HotelModel hotel = buscarHotelPorId(id);
        hotel.adicionarReserva(reserva);
        return hotelRepository.save(hotel);
    }
}