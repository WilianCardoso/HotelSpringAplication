package com.hotelspringapp.controller;

import com.hotelspringapp.model.*;
import com.hotelspringapp.service.*;

import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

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
    public String salvarReserva(
            @RequestParam Long idHospede,
            @RequestParam Long idHotel,
            @RequestParam int andar,
            @RequestParam int quarto,
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd'T'HH:mm") LocalDateTime dataCheckIn,
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd'T'HH:mm") LocalDateTime dataCheckOut,
            @RequestParam String status, Model model) {

        try {
            Reserva reserva = new Reserva();
            reserva.setHospede(hospedeService.buscarPorId(idHospede));
            reserva.setHotel(hotelService.buscarPorId(idHotel));
            reserva.setAndar(andar);
            reserva.setQuarto(quarto);
            reserva.setDataCheckIn(dataCheckIn);
            reserva.setDataCheckOut(dataCheckOut);
            reserva.setStatus(Reserva.StatusReserva.valueOf(status));

            reservaService.salvar(reserva);
            return "redirect:/reserva";

        } catch (IllegalArgumentException e) {
            model.addAttribute("erro", "Erro nas datas: " + e.getMessage());
        } catch (IllegalStateException e) {
            model.addAttribute("erro", "Conflito de reserva: " + e.getMessage());
        } catch (Exception e) {
            model.addAttribute("erro", "Erro ao criar reserva: " + e.getMessage());
        }

        // Recarrega os dados no formulário em caso de erro
        model.addAttribute("hospedes", hospedeService.listarTodos());
        model.addAttribute("hoteis", hotelService.listarTodos());
        model.addAttribute("idHospede", idHospede);
        model.addAttribute("idHotel", idHotel);
        model.addAttribute("andar", andar);
        model.addAttribute("quarto", quarto);
        model.addAttribute("dataCheckIn", dataCheckIn);
        model.addAttribute("dataCheckOut", dataCheckOut);
        model.addAttribute("status", status);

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
            @RequestParam Long idHotel,
            @RequestParam int andar,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime checkIn,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime checkOut) {

        try {
            Map<String, Object> disponibilidade = reservaService
                    .verificarDisponibilidadeCompleta(idHotel, andar, checkIn, checkOut);
            return ResponseEntity.ok(disponibilidade);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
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