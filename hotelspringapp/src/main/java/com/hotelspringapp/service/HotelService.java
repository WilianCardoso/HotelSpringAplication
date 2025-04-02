package com.hotelspringapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.hotelspringapp.model.Hotel;
import com.hotelspringapp.repository.HotelRepository;
import com.hotelspringapp.repository.ReservaRepository;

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
        return hotelRepository.findById(id).orElse(null);
    }
    public void salvar(Hotel hotel) {
        hotelRepository.save(hotel);
    }

    public boolean temReservas(Long idHotel) {
        return reservaRepository.existsByHotelId(idHotel);
    }

    public void excluir(Long id) {
        hotelRepository.deleteById(id);
    }
}