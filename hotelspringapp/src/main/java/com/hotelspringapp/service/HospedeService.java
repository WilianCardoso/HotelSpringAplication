package com.hotelspringapp.service;

import org.springframework.stereotype.Service;
import com.hotelspringapp.model.HospedeModel;
import lombok.RequiredArgsConstructor;
import com.hotelspringapp.repository.HospedeRepository;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class HospedeService {

    private final HospedeRepository hospedeRepository;

    public List<HospedeModel> listarTodos() {
        return hospedeRepository.findAll();
    }

    public Optional<HospedeModel> buscarPorId(Long id) {
        return hospedeRepository.findById(id);
    }

    public HospedeModel salvar(HospedeModel hospede) {
        return hospedeRepository.save(hospede);
    }

    public HospedeModel atualizar(Long id, HospedeModel hospedeAtualizado) {
        return hospedeRepository.findById(id).map(hospede -> {
            hospede.setNome(hospedeAtualizado.getNome());
            hospede.setDocumento(hospedeAtualizado.getDocumento());
            hospede.setTelefone(hospedeAtualizado.getTelefone());
            return hospedeRepository.save(hospede);
        }).orElseThrow(() -> new RuntimeException("Hóspede não encontrado!"));
    }

    public void deletar(Long id) {
        hospedeRepository.deleteById(id);
    }
}