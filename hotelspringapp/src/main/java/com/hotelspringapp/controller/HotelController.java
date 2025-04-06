package com.hotelspringapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.hotelspringapp.model.Hotel;
import com.hotelspringapp.service.HotelService;

import jakarta.persistence.EntityNotFoundException;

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

    @GetMapping("/novo")
    public String novoHotel(Model model) {
        model.addAttribute("hotel", new Hotel());
        return "form-hotel";
    }

    @PostMapping("/salvar")
    public String salvarHotel(@ModelAttribute Hotel hotel,
                             RedirectAttributes redirectAttributes) {
        try {
            hotelService.salvar(hotel);
            redirectAttributes.addFlashAttribute("sucesso",
                    hotel.getIdHotel() != null ? "Hotel atualizado com sucesso!" : "Hotel cadastrado com sucesso!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("erro", "Erro ao salvar hotel: " + e.getMessage());
        }
        return "redirect:/hotel";
    }

    @GetMapping("/editar/{id}")
    public String editarHotel(@PathVariable Long id, Model model) {
        try {
            model.addAttribute("hotel", hotelService.buscarPorId(id));
            return "form-hotel";
        } catch (EntityNotFoundException e) {
            return "redirect:/hotel";
        }
    }

    @PostMapping("/excluir/{id}")
    public String excluirHotel(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            hotelService.excluir(id);
            redirectAttributes.addFlashAttribute("sucesso", "Hotel excluído com sucesso!");
        } catch (EntityNotFoundException e) {
            redirectAttributes.addFlashAttribute("erro", "Hotel não encontrado!");
        } catch (IllegalStateException e) {
            redirectAttributes.addFlashAttribute("erro", e.getMessage());
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("erro", "Erro ao excluir hotel: " + e.getMessage());
        }
        return "redirect:/hotel";
    }
}