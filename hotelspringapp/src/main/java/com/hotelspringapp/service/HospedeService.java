package com.hotelspringapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.hotelspringapp.model.Hospede;
import com.hotelspringapp.repository.HospedeRepository;
import com.hotelspringapp.repository.ReservaRepository;

import java.util.List;

@Service
public class HospedeService {
    @Autowired
    private HospedeRepository hospedeRepository;

    @Autowired
    private ReservaRepository reservaRepository;

    public List<Hospede> listarTodos() {
        return hospedeRepository.findAll();
    }

    public Hospede buscarPorId(Long id) {
        return hospedeRepository.findById(id).orElse(null);
    }

    public Hospede salvar(Hospede hospede) {
        return hospedeRepository.save(hospede);
    }

    public void deletar(Long id) {
        hospedeRepository.deleteById(id);
    }

    public void excluir(Long id) {
        hospedeRepository.deleteById(id);
    }

    public boolean temReservas(Long idHospede) {
        return reservaRepository.existsByHospedeId(idHospede);
    }
}