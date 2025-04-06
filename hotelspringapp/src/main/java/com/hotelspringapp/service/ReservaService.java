package com.hotelspringapp.service;

import com.hotelspringapp.model.Reserva;
import com.hotelspringapp.repository.ReservaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReservaService {

    @Autowired
    private ReservaRepository reservaRepository;

    public List<Reserva> listarTodos() {
        return reservaRepository.findAll();
    }

    public Reserva buscarPorId(Long id) {
        return reservaRepository.findById(id).orElse(null);
    }

    public void salvar(Reserva reserva) {
        reservaRepository.save(reserva);
    }

    public void excluir(Long id) {
        reservaRepository.deleteById(id);
    }

    public List<Reserva> listarPorHospede(Long idHospede) {
        return reservaRepository.findByHospedeId(idHospede);
    }

    public List<Reserva> listarPorHospedeEHotel(Long idHospede, Long idHotel) {
        return reservaRepository.findByHospedeAndHotelId(idHospede, idHotel);
    }

    // 🔧 Adicione este método abaixo:
    public boolean verificarSeHotelTemReservas(Long idHotel) {
        return reservaRepository.existsByHotelId(idHotel);
    }
}