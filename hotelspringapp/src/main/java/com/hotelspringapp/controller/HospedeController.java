package com.hotelspringapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import com.hotelspringapp.model.Hospede;
import com.hotelspringapp.service.HospedeService;

@Controller
@RequestMapping("/hospede")
public class HospedeController {
    @Autowired
    private HospedeService hospedeService;

    @GetMapping
    public String listarHospedes(Model model) {
        model.addAttribute("hospedes", hospedeService.listarTodos());
        return "hospede";
    }

    @GetMapping("/{id}")
    public String verHospede(@PathVariable Long id, Model model) {
        // Buscar o hóspede pelo ID
        Hospede hospede = hospedeService.buscarPorId(id);

        if (hospede == null) {

            return "erro";
        }
        model.addAttribute("hospede", hospede);
        model.addAttribute("reservas", hospede.getReservas());

        return "detalhes-hospede";
    }

}