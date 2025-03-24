package com.hotelspringapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.hotelspringapp.exception.RecursoNaoEncontradoException;
import com.hotelspringapp.model.HotelModel;
import com.hotelspringapp.model.ReservaModel;
import com.hotelspringapp.service.HotelService;

@Controller
@RequestMapping("/hotel")
public class HotelController {

    @Autowired
    private HotelService hotelService;

    // Listar todos os hotéis
    @GetMapping
    public String listarHoteis(Model model) {
        List<HotelModel> hoteis = hotelService.listarHoteis();
        model.addAttribute("hoteis", hoteis);
        return "hotel/lista"; // Nome do template (hotel/lista.html)
    }

    @GetMapping("/{id}")
    public String buscarHotelPorId(@PathVariable Long id, Model model) {
        try {
            HotelModel hotel = hotelService.buscarHotelPorId(id);
            model.addAttribute("hotel", hotel);
            return "hotel/detalhes"; // Nome do template (hotel/detalhes.html)
        } catch (RecursoNaoEncontradoException e) {
            return "erro"; // Nome do template de erro
        }
    }

    // Adicionar uma reserva a um hotel
    @PostMapping("/{id}/reserva")
    public String adicionarReservaAoHotel(@PathVariable Long id, @RequestBody ReservaModel reserva) {
        hotelService.adicionarReservaAoHotel(id, reserva);
        return "redirect:/hotel/" + id; // Redireciona para a página de detalhes do hotel
    }
}