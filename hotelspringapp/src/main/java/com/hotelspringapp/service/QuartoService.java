package com.hotelspringapp.service;

import com.hotelspringapp.model.Quarto;
import com.hotelspringapp.repository.QuartoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuartoService {

    @Autowired
    private QuartoRepository quartoRepository;

    public List<Quarto> listarTodos() {
        return quartoRepository.findAll();
    }

    public Quarto buscarPorId(Long id) {
        return quartoRepository.findById(id).orElse(null);
    }

    public void salvar(Quarto quarto) {
        quartoRepository.save(quarto);
    }

    public void deletar(Long id) {
        quartoRepository.deleteById(id);
    }
}