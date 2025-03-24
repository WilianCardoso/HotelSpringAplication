package com.hotelspringapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.hotelspringapp.exception.RecursoNaoEncontradoException;
import com.hotelspringapp.model.ReservaModel;
import com.hotelspringapp.service.ReservaService;

import java.util.List;

@RestController
@RequestMapping("/reserva")
public class ReservaController {

    @Autowired
    private ReservaService reservaService;

    // Listar todas as reservas
    @GetMapping
    public List<ReservaModel> listarReservas() {
        return reservaService.listarReservas();
    }

   @GetMapping("/{id}")
public ResponseEntity<ReservaModel> buscarReservaPorId(@PathVariable Long id) {
    try {
        ReservaModel reserva = reservaService.buscarReservaPorId(id);
        return ResponseEntity.ok(reserva); // Retorna 200 OK com a reserva encontrada
    } catch (RecursoNaoEncontradoException e) {
        return ResponseEntity.notFound().build(); // Retorna 404 caso a reserva não seja encontrada
    }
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

    @GetMapping("/hospede/{hospedeId}/hotel/{hotelId}")
    public List<ReservaModel> listarReservasPorHospedeEHotel(
            @PathVariable Long hospedeId,
            @PathVariable Long hotelId) {
        return reservaService.listarReservasPorHospedeEHotel(hospedeId, hotelId);
    }

    @GetMapping("/css/style.css")
    public ResponseEntity<Resource> serveCss() {
        Resource css = new ClassPathResource("static/css/style.css");
        return ResponseEntity.ok()
               .contentType(MediaType.valueOf("text/css"))
               .body(css);
    }
}
