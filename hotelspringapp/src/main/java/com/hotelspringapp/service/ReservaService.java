package com.hotelspringapp.service;

import com.hotelspringapp.model.Reserva;
import com.hotelspringapp.repository.ReservaRepository;
import jakarta.persistence.EntityNotFoundException;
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
        return reservaRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Reserva não encontrada"));
    }

    public Reserva salvar(Reserva reserva) {
        if (reserva.getDataCheckOut().isBefore(reserva.getDataCheckIn())) {
            throw new IllegalArgumentException("Data de check-out não pode ser anterior ao check-in");
        }

        if (!verificarQuartoDisponivel(reserva)) {
            throw new IllegalArgumentException("O quarto já está ocupado nesse período. Escolha outro.");
        }

        return reservaRepository.save(reserva);
    }

    public void excluir(Long id) {
        Reserva reserva = buscarPorId(id);

        if ("CHECKIN_REALIZADO".equals(reserva.getStatus())) {
            throw new IllegalStateException("Não é possível excluir uma reserva com check-in realizado.");
        }

        reservaRepository.deleteById(id);
    }

    public List<Reserva> listarPorHospede(Long idHospede) {
        return reservaRepository.findByHospedeId(idHospede);
    }

    public List<Reserva> listarPorHospedeEHotel(Long idHospede, Long idHotel) {
        return reservaRepository.findByHospedeAndHotelId(idHospede, idHotel);
    }

    private boolean verificarQuartoDisponivel(Reserva reserva) {
        int reservasParaEsseQuarto = reservaRepository.countReservasParaQuarto(
                reserva.getHotel().getIdHotel(),
                reserva.getAndar(),
                reserva.getQuarto(),
                reserva.getDataCheckIn(),
                reserva.getDataCheckOut());
        return reservasParaEsseQuarto == 0;
    }

    public boolean verificarSeHotelTemReservas(Long idHotel) {
        return reservaRepository.existsByHotelId(idHotel);
    }

    public boolean existemReservasPorHospede(Long idHospede) {
        return !reservaRepository.findByHospedeId(idHospede).isEmpty();
    }
}