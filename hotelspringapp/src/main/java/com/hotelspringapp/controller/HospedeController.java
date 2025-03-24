package com.hotelspringapp.controller;

import java.util.List;


import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import com.hotelspringapp.exception.RecursoNaoEncontradoException;
import com.hotelspringapp.model.HospedeModel;
import com.hotelspringapp.service.HospedeService;

import lombok.RequiredArgsConstructor;

@Controller
@RequestMapping("/hospede")
@RequiredArgsConstructor
public class HospedeController {

    private final HospedeService hospedeService;

    @GetMapping
    public String listarTodos(Model model) {
        List<HospedeModel> hospedes = hospedeService.listarTodos();
        model.addAttribute("hospedes", hospedes); // Passa a lista de hospedes para o template
        return "hospede"; // Nome do template (hospede.html)
    }

    @GetMapping("/{id}")
    public String buscarPorId(@PathVariable Long id, Model model) {
        try {
            HospedeModel hospede = hospedeService.buscarPorId(id);
            model.addAttribute("hospede", hospede); // Passa o hospede encontrado para o template
            return "hospede"; // Nome do template
        } catch (RecursoNaoEncontradoException e) {
            return "erro"; // Nome do template de erro, se necessário
        }
    }

    @PostMapping
    public String criar(@RequestBody HospedeModel hospede) {
        hospedeService.salvar(hospede);
        return "redirect:/hospede"; // Redireciona para a lista após salvar
    }

    @PutMapping("/{id}")
    public ResponseEntity<HospedeModel> atualizar(@PathVariable Long id, @RequestBody HospedeModel hospede) {
        try {
            HospedeModel atualizado = hospedeService.atualizar(id, hospede);
            return ResponseEntity.ok(atualizado);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        hospedeService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}