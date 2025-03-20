package com.hotelspringapp.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.hotelspringapp.model.HospedeModel;
import com.hotelspringapp.service.HospedeService;

import java.util.List;

@RestController
@RequestMapping("/hospedes")
@RequiredArgsConstructor
public class HospedeController {

    private final HospedeService hospedeService;

    @GetMapping
    public List<HospedeModel> listarTodos() {
        return hospedeService.listarTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<HospedeModel> buscarPorId(@PathVariable Long id) {
        return hospedeService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public HospedeModel criar(@RequestBody HospedeModel hospede) {
        return hospedeService.salvar(hospede);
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