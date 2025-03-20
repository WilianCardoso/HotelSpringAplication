package com.hotelspringapp.controller;

import com.hotelspringapp.repository.HotelRepository;
import com.hotelspringapp.service.HotelService;
import com.hotelspringapp.model.HotelModel;
import com.hotelspringapp.model.ReservaModel;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/hoteis")
public class HotelController {

    @Autowired
    private HotelService hotelService;

    // Listar todos os hotéis
    @GetMapping
    public List<HotelModel> listarHoteis() {
        return hotelService.listarHoteis();
    }

    // Buscar um hotel por ID
    @GetMapping("/{id}")
    public Optional<HotelModel> buscarHotelPorId(@PathVariable Long id) {
        return hotelService.buscarHotelPorId(id);
    }

    // Adicionar uma reserva a um hotel
    @PostMapping("/{id}/reservas")
    public HotelModel adicionarReservaAoHotel(@PathVariable Long id, @RequestBody ReservaModel reserva) {
        return hotelService.adicionarReservaAoHotel(id, reserva);
    }
}
