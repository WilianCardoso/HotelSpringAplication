package com.hotelspringapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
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
        model.addAttribute("hospede", hospedeService.buscarPorId(id));
        return "detalhes-hospede";
    }
}