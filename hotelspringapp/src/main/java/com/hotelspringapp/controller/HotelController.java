package com.hotelspringapp.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hotelspringapp.model.HotelModel;
import com.hotelspringapp.model.ReservaModel;
import com.hotelspringapp.service.HotelService;

@RestController
@RequestMapping("/hotel.html")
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
    @PostMapping("/{id}/reserva")
    public HotelModel adicionarReservaAoHotel(@PathVariable Long id, @RequestBody ReservaModel reserva) {
        return hotelService.adicionarReservaAoHotel(id, reserva);
    }
}
