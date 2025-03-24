package com.hotelspringapp.service;

import com.hotelspringapp.exception.RecursoNaoEncontradoException;
import com.hotelspringapp.model.HospedeModel;
import com.hotelspringapp.repository.HospedeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class HospedeService {

    private final HospedeRepository hospedeRepository;

    public List<HospedeModel> listarTodos() {
        return hospedeRepository.findAll();
    }

    public HospedeModel buscarPorId(Long id) {
        return hospedeRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Hóspede não encontrado com ID: " + id));
    }

    @Transactional
    public HospedeModel salvar(HospedeModel hospede) {
        return hospedeRepository.save(hospede);
    }

    @Transactional
    public HospedeModel atualizar(Long id, HospedeModel hospedeAtualizado) {
        HospedeModel hospede = buscarPorId(id);
        hospede.setNome(hospedeAtualizado.getNome());
        hospede.setCpf(hospedeAtualizado.getCpf());
        hospede.setTelefone(hospedeAtualizado.getTelefone());
        return hospedeRepository.save(hospede);
    }

    @Transactional
    public void deletar(Long id) {
        if (!hospedeRepository.existsById(id)) {
            throw new RecursoNaoEncontradoException("Hóspede não encontrado com ID: " + id);
        }
        hospedeRepository.deleteById(id);
    }
}