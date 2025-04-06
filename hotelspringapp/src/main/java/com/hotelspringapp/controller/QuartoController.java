package com.hotelspringapp.controller;

import com.hotelspringapp.model.Quarto;
import com.hotelspringapp.service.HotelService;
import com.hotelspringapp.service.QuartoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/quarto")
public class QuartoController {

    @Autowired
    private QuartoService quartoService;

    @Autowired
    private HotelService hotelService;

    @GetMapping
    public String listarQuartos(Model model) {
        model.addAttribute("quartos", quartoService.listarTodos());
        return "quarto";
    }

    @GetMapping("/novo")
    public String novoQuarto(Model model) {
        model.addAttribute("quarto", new Quarto());
        model.addAttribute("hoteis", hotelService.listarTodos());
        return "form-quarto";
    }

    @PostMapping
    public String salvarQuarto(@ModelAttribute Quarto quarto) {
        quartoService.salvar(quarto);
        return "redirect:/quarto";
    }

    @GetMapping("/{id}")
    public String verQuarto(@PathVariable Long id, Model model) {
        model.addAttribute("quarto", quartoService.buscarPorId(id));
        return "detalhes-quarto";
    }

    @GetMapping("/excluir/{id}")
    public String excluirQuarto(@PathVariable Long id) {
        quartoService.deletar(id);
        return "redirect:/quarto";
    }
}