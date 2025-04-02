package com.hotelspringapp.controller;

import com.hotelspringapp.model.*;
import com.hotelspringapp.service.*;

import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

//comentario
@Controller
@RequestMapping("/reserva")
public class ReservaController {
    @Autowired
    private ReservaService reservaService;

    @Autowired
    private HospedeService hospedeService;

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
        model.addAttribute("reserva", new Reserva());
        model.addAttribute("hospedes", hospedeService.listarTodos());
        model.addAttribute("hoteis", hotelService.listarTodos());
        return "form-reserva";
    }

    @PostMapping
    public String salvarReserva(Reserva reserva, Model model) {
        try {
            // Buscar e definir o hotel pelo ID
            if (reserva.getHotel() != null && reserva.getHotel().getIdHotel() != null) {
                reserva.setHotel(hotelService.buscarPorId(reserva.getHotel().getIdHotel()));
            } else {
                throw new IllegalArgumentException("Hotel não selecionado.");
            }

            // Buscar e definir o hóspede pelo ID
            if (reserva.getHospede() != null && reserva.getHospede().getIdHospede() != null) {
                reserva.setHospede(hospedeService.buscarPorId(reserva.getHospede().getIdHospede()));
            } else {
                throw new IllegalArgumentException("Hóspede não selecionado.");
            }

            // Salvar reserva
            reservaService.salvar(reserva);
            return "redirect:/reserva";

        } catch (IllegalArgumentException e) {
            model.addAttribute("erro", "Erro: " + e.getMessage());
        } catch (Exception e) {
            model.addAttribute("erro", "Erro ao criar reserva: " + e.getMessage());
        }
        // Recarregar listas no formulário
        model.addAttribute("hospedes", hospedeService.listarTodos());
        model.addAttribute("hoteis", hotelService.listarTodos());

        return "form-reserva";

    }

    @GetMapping("/{id}")
    public String verReserva(@PathVariable Long id, Model model) {
        model.addAttribute("reserva", reservaService.buscarPorId(id));
        model.addAttribute("modoHospedeHotel", false);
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

    @GetMapping("/excluir/{id}")
    public String excluirReserva(@PathVariable Long id) {
        reservaService.excluir(id);
        return "redirect:/reserva";
    }

    @GetMapping("/verificar")
    public ResponseEntity<?> verificarDisponibilidade(
            @ModelAttribute Reserva reserva) {

        try {
            // Buscar e definir o hotel pelo ID
            if (reserva.getHotel() != null && reserva.getHotel().getIdHotel() != null) {
                reserva.setHotel(hotelService.buscarPorId(reserva.getHotel().getIdHotel()));
            } else {
                throw new IllegalArgumentException("Hotel não selecionado.");
            }

            // Verificar disponibilidade com os dados da reserva
            Map<String, Object> disponibilidade = reservaService
                    .verificarDisponibilidadeCompleta(
                            reserva.getHotel().getIdHotel(),
                            reserva.getAndar(),
                            reserva.getDataCheckIn(),
                            reserva.getDataCheckOut());

            return ResponseEntity.ok(disponibilidade);

        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body("Erro: " + e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Erro ao verificar disponibilidade: " + e.getMessage());
        }
    }

    @GetMapping("/editar/{id}")
    public String editarReserva(@PathVariable Long id, Model model) {
        Reserva reserva = reservaService.buscarPorId(id);
        if (reserva == null) {
            return "redirect:/reserva";
        }

        model.addAttribute("reserva", reserva);
        model.addAttribute("hospedes", hospedeService.listarTodos());
        model.addAttribute("hoteis", hotelService.listarTodos());
        return "form-reserva";
    }
}