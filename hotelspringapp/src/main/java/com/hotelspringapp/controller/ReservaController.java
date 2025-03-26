package com.hotelspringapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.hotelspringapp.exception.RecursoNaoEncontradoException;
import com.hotelspringapp.model.ReservaModel;
import com.hotelspringapp.service.ReservaService;

import java.util.List;

@Controller
@RequestMapping("/reserva")
public class ReservaController {

    @Autowired
    private ReservaService reservaService;

    // Listar todas as reservas
    @GetMapping
    public String listarReservas(Model model) {
        List<ReservaModel> reservas = reservaService.listarReservas();
        model.addAttribute("reservas", reservas);
        model.addAttribute("modoLista", true); // Adiciona flag para modo lista
        return "reserva";
    }

    @GetMapping("/{idReserva}")
    public String buscarReservaPorId(@PathVariable Long idReserva, Model model) {
        try {
            ReservaModel reserva = reservaService.buscarReservaPorId(idReserva);
            model.addAttribute("reserva", reserva);
            model.addAttribute("modoDetalhes", true); // Adiciona flag para modo detalhes
            return "reserva";
        } catch (RecursoNaoEncontradoException e) {
            return "erro";
        }
    }

    // Criar uma nova reserva
    @PostMapping
    public String criarReserva(@ModelAttribute ReservaModel reserva) {
        reservaService.criarReserva(reserva);
        return "redirect:/reserva";
    }

    // Atualizar uma reserva existente
    @PutMapping("/{idReserva}")
    public String atualizarReserva(@PathVariable Long idReserva, @RequestBody ReservaModel reservaAtualizada) {
        reservaService.atualizarReserva(idReserva, reservaAtualizada);
        return "redirect:/reserva/" + idReserva; // Redireciona para os detalhes da reserva
    }

    // Excluir uma reserva
    @DeleteMapping("/{idReserva}")
    public String excluirReserva(@PathVariable Long idReserva) {
        reservaService.excluirReserva(idReserva);
        return "redirect:/reserva"; // Redireciona para a lista de reservas
    }

    // Listar reservas por hóspede e hotel
    @GetMapping("/hospede/{idHospede}/hotel/{idHotel}")
    public String listarReservasPorHospedeEHotel(
            @PathVariable Long idHospede,
            @PathVariable Long idHotel, 
            Model model) {
        List<ReservaModel> reservas = reservaService.listarReservasPorHospedeEHotel(idHospede, idHotel);
        model.addAttribute("reservas", reservas);
        model.addAttribute("modoHospedeHotel", true); // Adiciona flag para este modo
        // Você precisaria injetar os serviços de Hospede e Hotel para buscar estas entidades
        // model.addAttribute("hospede", hospedeService.buscarPorId(hospedeId));
        // model.addAttribute("hotel", hotelService.buscarPorId(hotelId));
        return "reserva";
    }
}