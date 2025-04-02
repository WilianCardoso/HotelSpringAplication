package com.hotelspringapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.hotelspringapp.model.Hotel;
import com.hotelspringapp.repository.HotelRepository;
import com.hotelspringapp.repository.ReservaRepository;
import jakarta.persistence.EntityNotFoundException;

import java.util.List;

@Service
public class HotelService {

    @Autowired
    private HotelRepository hotelRepository;

    @Autowired
    private ReservaRepository reservaRepository;

    public List<Hotel> listarTodos() {
        return hotelRepository.findAll();
    }

    public Hotel buscarPorId(Long id) {
        return hotelRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Hotel não encontrado"));
    }

    public void salvar(Hotel hotel) {
        hotelRepository.save(hotel);
    }

    public boolean temReservas(Long idHotel) {
        return reservaRepository.existsByHotelId(idHotel);
    }

    public void excluir(Long idHotel) {
        if (reservaRepository.existsByHotelId(idHotel)) {
            throw new IllegalStateException("Não é possível excluir um hotel com reservas ativas.");
        }
        hotelRepository.deleteById(idHotel);
    }
}