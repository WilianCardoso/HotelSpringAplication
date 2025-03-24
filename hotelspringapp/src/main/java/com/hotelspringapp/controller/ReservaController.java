package com.hotelspringapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.hotelspringapp.model.ReservaModel;
import com.hotelspringapp.service.ReservaService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/reserva.html")
public class ReservaController {

    @Autowired
    private ReservaService reservaService;

    // Listar todas as reservas
    @GetMapping
    public List<ReservaModel> listarReservas() {
        return reservaService.listarReservas();
    }

    // Buscar uma reserva por ID
    @GetMapping("/{id}")
    public Optional<ReservaModel> buscarReservaPorId(@PathVariable Long id) {
        return reservaService.buscarReservaPorId(id);
    }

    // Criar uma nova reserva
    @PostMapping
    public ReservaModel criarReserva(@RequestBody ReservaModel reserva) {
        return reservaService.criarReserva(reserva);
    }

    // Atualizar uma reserva existente
    @PutMapping("/{id}")
    public ReservaModel atualizarReserva(@PathVariable Long id, @RequestBody ReservaModel reservaAtualizada) {
        return reservaService.atualizarReserva(id, reservaAtualizada);
    }

    // Excluir uma reserva
    @DeleteMapping("/{id}")
    public void excluirReserva(@PathVariable Long id) {
        reservaService.excluirReserva(id);
    }
}
