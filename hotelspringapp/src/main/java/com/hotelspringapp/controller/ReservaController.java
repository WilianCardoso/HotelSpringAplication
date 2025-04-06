package com.hotelspringapp.controller;

import com.hotelspringapp.model.*;
import com.hotelspringapp.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@Controller
@RequestMapping("/reserva")
public class ReservaController {

    @Autowired
    private ReservaService reservaService;
    @Autowired
    private HospedeService hospedeService;
    @Autowired
    private QuartoService quartoService;
    @Autowired
    private HotelService hotelService;

    @GetMapping
    public String listarReservas(Model model) {
        model.addAttribute("reservas", reservaService.listarTodos());
        model.addAttribute("modoLista", true);
        model.addAttribute("modoHospedeHotel", false);
        return "reserva";
    }

    @GetMapping("/nova")
    public String novaReserva(Model model) {
        model.addAttribute("hospedes", hospedeService.listarTodos());
        model.addAttribute("quartos", quartoService.listarTodos());
        model.addAttribute("hoteis", hotelService.listarTodos());
        return "form-reserva";
    }

    @PostMapping
    public String salvarReserva(@RequestParam Long idHospede,
            @RequestParam Long idQuarto,
            @RequestParam Long idHotel,
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd'T'HH:mm") LocalDateTime dataCheckIn,
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd'T'HH:mm") LocalDateTime dataCheckOut,
            @RequestParam String status) {

        Hospede hospede = hospedeService.buscarPorId(idHospede);
        Quarto quarto = quartoService.buscarPorId(idQuarto);
        Hotel hotel = hotelService.buscarPorId(idHotel);

        Reserva reserva = new Reserva();
        reserva.setHospede(hospede);
        reserva.setQuarto(quarto);
        reserva.setHotel(hotel);
        reserva.setDataCheckIn(dataCheckIn);
        reserva.setDataCheckOut(dataCheckOut);
        reserva.setStatus(status);

        reservaService.salvar(reserva);
        return "redirect:/reserva";
    }

    @GetMapping("/hospede/{idHospede}/hotel/{idHotel}")
    public String reservasPorHospedeEHotel(@PathVariable Long idHospede,
            @PathVariable Long idHotel,
            Model model) {
        Hospede hospede = hospedeService.buscarPorId(idHospede);
        Hotel hotel = hotelService.buscarPorId(idHotel);

        model.addAttribute("reservas", reservaService.listarPorHospedeEHotel(idHospede, idHotel));
        model.addAttribute("hospede", hospede);
        model.addAttribute("hotel", hotel);
        model.addAttribute("modoHospedeHotel", true);
        return "reserva";
    }

    @GetMapping("/hospede/{idHospede}")
    public String reservasPorHospede(@PathVariable Long idHospede, Model model) {
        Hospede hospede = hospedeService.buscarPorId(idHospede);
        model.addAttribute("reservas", reservaService.listarPorHospede(idHospede));
        model.addAttribute("hospede", hospede);
        model.addAttribute("modoHospedeHotel", true);
        return "reserva";
    }

    @GetMapping("/editar/{id}")
    public String editarReserva(@PathVariable Long id, Model model) {
        model.addAttribute("reserva", reservaService.buscarPorId(id));
        model.addAttribute("hospedes", hospedeService.listarTodos());
        model.addAttribute("quartos", quartoService.listarTodos());
        model.addAttribute("hoteis", hotelService.listarTodos());
        return "form-reserva";
    }

    @PostMapping("/deletar/{id}")
    public String deletarReserva(@PathVariable Long id) {
        reservaService.excluir(id);
        return "redirect:/reserva";
    }

    @GetMapping("/{id:[0-9]+}")
    public String verReserva(@PathVariable Long id, Model model) {
        model.addAttribute("reserva", reservaService.buscarPorId(id));
        model.addAttribute("modoHospedeHotel", false);
        return "reserva";
    }
}