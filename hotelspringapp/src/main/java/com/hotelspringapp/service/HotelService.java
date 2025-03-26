package com.hotelspringapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.hotelspringapp.model.Hotel;
import com.hotelspringapp.repository.HotelRepository;

import java.util.List;

@Service
public class HotelService {
    @Autowired
    private HotelRepository hotelRepository;

    public List<Hotel> listarTodos() {
        return hotelRepository.findAll();
    }

    public Hotel buscarPorId(Long id) {
        return hotelRepository.findById(id).orElse(null);
    }

    public Hotel salvar(Hotel hotel) {
        return hotelRepository.save(hotel);
    }

    public void deletar(Long id) {
        hotelRepository.deleteById(id);
    }
}