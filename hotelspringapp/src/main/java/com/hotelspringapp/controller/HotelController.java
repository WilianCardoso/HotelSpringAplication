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
        return "hotel"; // Nome do template (hotel.html)
    }

    @GetMapping("/{idHotel}")
    public String buscarHotelPorId(@PathVariable Long idHotel, Model model) {
        try {
            HotelModel hotel = hotelService.buscarHotelPorId(idHotel);
            model.addAttribute("hotel", hotel);
            return "hotel"; // Nome do template (hotel.html)
        } catch (RecursoNaoEncontradoException e) {
            return "erro"; // Nome do template de erro
        }
    }

    // Adicionar uma reserva a um hotel
    @PostMapping("/{idHotel}/reserva")
    public String adicionarReservaAoHotel(@PathVariable Long idHotel, @RequestBody ReservaModel reserva) {
        hotelService.adicionarReservaAoHotel(idHotel, reserva);
        return "redirect:/hotel/" + idHotel; // Redireciona para a página de detalhes do hotel
    }
}