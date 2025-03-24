package com.hotelspringapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hotelspringapp.exception.RecursoNaoEncontradoException;
import com.hotelspringapp.model.HotelModel;
import com.hotelspringapp.model.ReservaModel;
import com.hotelspringapp.service.HotelService;

@RestController
@RequestMapping("/hotel")
public class HotelController {

    @Autowired
    private HotelService hotelService;

    // Listar todos os hotéis
    @GetMapping
    public List<HotelModel> listarHoteis() {
        return hotelService.listarHoteis();
    }

    @GetMapping("/{id}")
    public ResponseEntity<HotelModel> buscarHotelPorId(@PathVariable Long id) {
        try {
            HotelModel hotel = hotelService.buscarHotelPorId(id);
            return ResponseEntity.ok(hotel); // Retorna 200 OK com o hotel encontrado
        } catch (RecursoNaoEncontradoException e) {
            return ResponseEntity.notFound().build(); // Retorna 404 caso o hotel não seja encontrado
        }
    }

    // Adicionar uma reserva a um hotel
    @PostMapping("/{id}/reserva")
    public HotelModel adicionarReservaAoHotel(@PathVariable Long id, @RequestBody ReservaModel reserva) {
        return hotelService.adicionarReservaAoHotel(id, reserva);
    }

    @GetMapping("/css/style.css")
    public ResponseEntity<Resource> serveCss() {
        Resource css = new ClassPathResource("static/css/style.css");
        return ResponseEntity.ok()
               .contentType(MediaType.valueOf("text/css"))
               .body(css);
    }
}
