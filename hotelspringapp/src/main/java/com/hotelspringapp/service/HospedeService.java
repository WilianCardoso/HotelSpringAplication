package com.hotelspringapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.hotelspringapp.model.Hospede;
import com.hotelspringapp.repository.HospedeRepository;

import java.util.List;

@Service
public class HospedeService {
    @Autowired
    private HospedeRepository hospedeRepository;

    @Autowired
    private ReservaService reservaService;

    public List<Hospede> listarTodos() {
        return hospedeRepository.findAll();
    }

    public Hospede buscarPorId(Long id) {
        return hospedeRepository.findById(id).orElse(null);
    }

    public Hospede salvar(Hospede hospede) {
        return hospedeRepository.save(hospede);
    }

    public void excluir(Long id) {
        if (temReservas(id)) {
            throw new IllegalStateException("Não é possível excluir: hóspede possui reservas associadas!");
        }
        hospedeRepository.deleteById(id);
    }

    public boolean temReservas(Long idHospede) {
        return reservaService.verificarSeHotelTemReservas(idHospede);
    }
}