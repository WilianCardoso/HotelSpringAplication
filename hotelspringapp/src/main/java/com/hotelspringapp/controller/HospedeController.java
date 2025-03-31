package com.hotelspringapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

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

    @GetMapping("/{id}")
    public String verHospede(@PathVariable Long id, Model model) {
        // Buscar o hóspede pelo ID
        Hospede hospede = hospedeService.buscarPorId(id);

        if (hospede == null) {

            return "erro";
        }
        model.addAttribute("hospede", hospede);
        model.addAttribute("reservas", hospede.getReservas());

        return "detalhes-hospede";
    }

        // Formulário para novo hóspede
    @GetMapping("/novo")
    public String novoHospede(Model model) {
        model.addAttribute("hospede", new Hospede());
        return "form-hospede";
    }

    // Salvar ou atualizar hóspede
    @PostMapping("/salvar")
    public String salvarHospede(@ModelAttribute Hospede hospede) {
        hospedeService.salvar(hospede);
        return "redirect:/hospede";
    }

    // Formulário para editar hóspede
    @GetMapping("/editar/{id}")
    public String editarHospede(@PathVariable Long id, Model model) {
        Hospede hospede = hospedeService.buscarPorId(id);
        if (hospede == null) {
            return "erro";
        }
        model.addAttribute("hospede", hospede);
        return "form-hospede";
    }

    // Excluir hóspede
    @GetMapping("/excluir/{id}")
    public String excluirHospede(@PathVariable Long id) {
        hospedeService.excluir(id);
        return "redirect:/hospede";
    }

}