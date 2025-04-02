package com.hotelspringapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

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

    @GetMapping("/detalhes/{id}")
    public String verHospede(@PathVariable Long id, Model model) {
        Hospede hospede = hospedeService.buscarPorId(id);

        if (hospede == null) {
            return "erro";
        }
        
        model.addAttribute("hospede", hospede);
        model.addAttribute("reservas", hospede.getReservas());

        return "detalhes-hospede";
    }

    @GetMapping("/novo")
    public String novoHospede(Model model) {
        model.addAttribute("hospede", new Hospede());
        return "form-hospede";
    }

    @PostMapping("/salvar")
    public String salvarHospede(@ModelAttribute Hospede hospede) {
        hospedeService.salvar(hospede);
        return "redirect:/hospede";
    }

    @GetMapping("/editar/{id}")
    public String editarHospede(@PathVariable Long id, Model model) {
        Hospede hospede = hospedeService.buscarPorId(id);
        if (hospede == null) {
            return "erro";
        }
        model.addAttribute("hospede", hospede); // Certifique-se que está usando "hospede" como nome do atributo
        return "form-hospede";
    }

    @GetMapping("/excluir/{id}")
    public String excluirHospede(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            if (hospedeService.temReservas(id)) {
                redirectAttributes.addFlashAttribute("erro", "Não é possível excluir: hóspede possui reservas associadas!");
            } else {
                hospedeService.excluir(id);
                redirectAttributes.addFlashAttribute("sucesso", "Hóspede excluído com sucesso!");
            }
        } catch (DataIntegrityViolationException e) {
            redirectAttributes.addFlashAttribute("erro", "Erro ao excluir: hóspede possui reservas associadas!");
        }
        return "redirect:/hospede";
    }

}