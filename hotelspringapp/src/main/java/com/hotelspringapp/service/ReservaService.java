package com.hotelspringapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.hotelspringapp.model.ReservaModel;
import com.hotelspringapp.repository.ReservaRepository;

import java.util.List;
import java.util.Optional;

@Service
public class ReservaService {

    @Autowired
    private ReservaRepository reservaRepository;

    // Listar todas as reservas
    public List<ReservaModel> listarReservas() {
        return reservaRepository.findAll();
    }

    // Buscar uma reserva por ID
    public Optional<ReservaModel> buscarReservaPorId(Long id) {
        return reservaRepository.findById(id);
    }

    // Criar uma nova reserva
    public ReservaModel criarReserva(ReservaModel reserva) {
        return reservaRepository.save(reserva);
    }

    // Atualizar uma reserva existente
    public ReservaModel atualizarReserva(Long id, ReservaModel reservaAtualizada) {
        return reservaRepository.findById(id)
                .map(reserva -> {
                    reserva.setDataCheckIn(reservaAtualizada.getDataCheckIn());
                    reserva.setDataCheckOut(reservaAtualizada.getDataCheckOut());
                    reserva.setHotel(reservaAtualizada.getHotel());
                    return reservaRepository.save(reserva);
                })
                .orElseThrow(() -> new RuntimeException("Reserva não encontrada com o ID: " + id));
    }

    // Excluir uma reserva
    public void excluirReserva(Long id) {
        reservaRepository.deleteById(id);
    }
}
