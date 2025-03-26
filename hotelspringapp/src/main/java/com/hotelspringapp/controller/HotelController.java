package com.hotelspringapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.hotelspringapp.service.HotelService;

@Controller
@RequestMapping("/hotel")
public class HotelController {
    @Autowired
    private HotelService hotelService;

    @GetMapping
    public String listarHoteis(Model model) {
        model.addAttribute("hoteis", hotelService.listarTodos());
        return "hotel";
    }

    @GetMapping("/{id}")
    public String verHotel(@PathVariable Long id, Model model) {
        model.addAttribute("hotel", hotelService.buscarPorId(id));
        return "detalhes-hotel";
    }
}