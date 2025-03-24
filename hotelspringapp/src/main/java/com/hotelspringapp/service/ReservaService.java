package com.hotelspringapp.service;

import com.hotelspringapp.exception.RecursoNaoEncontradoException;
import com.hotelspringapp.model.ReservaModel;
import com.hotelspringapp.repository.ReservaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ReservaService {

    private final ReservaRepository reservaRepository;

    public List<ReservaModel> listarReservas() {
        return reservaRepository.findAll();
    }

    public ReservaModel buscarReservaPorId(Long id) {
        return reservaRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Reserva não encontrada com ID: " + id));
    }

    @Transactional
    public ReservaModel criarReserva(ReservaModel reserva) {
        return reservaRepository.save(reserva);
    }

    @Transactional
    public ReservaModel atualizarReserva(Long id, ReservaModel reservaAtualizada) {
        ReservaModel reserva = buscarReservaPorId(id);
        reserva.setDataCheckIn(reservaAtualizada.getDataCheckIn());
        reserva.setDataCheckOut(reservaAtualizada.getDataCheckOut());
        reserva.setHotel(reservaAtualizada.getHotel());
        return reservaRepository.save(reserva);
    }

    @Transactional
    public void excluirReserva(Long id) {
        if (!reservaRepository.existsById(id)) {
            throw new RecursoNaoEncontradoException("Reserva não encontrada com ID: " + id);
        }
        reservaRepository.deleteById(id);
    }

    public List<ReservaModel> listarReservasPorHospedeEHotel(Long hospedeId, Long hotelId) {
        return reservaRepository.findByHospedeIdAndHotelId(hospedeId, hotelId);
    }
}