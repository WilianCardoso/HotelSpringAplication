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

    public Reserva salvar(Reserva reserva) {
        validarDatasReserva(reserva);
        
        if (reserva.getIdReserva() != null) {
            Reserva existente = buscarPorId(reserva.getIdReserva());
            existente.setHospede(reserva.getHospede());
            existente.setHotel(reserva.getHotel());
            existente.setAndar(reserva.getAndar());
            existente.setQuarto(reserva.getQuarto());
            existente.setDataCheckIn(reserva.getDataCheckIn());
            existente.setDataCheckOut(reserva.getDataCheckOut());
            existente.setStatus(reserva.getStatus());
            return reservaRepository.save(existente);
        } else {
            return reservaRepository.save(reserva);
        }
    }

    private void validarDatasReserva(Reserva reserva) {
        if (reserva.getDataCheckOut().isBefore(reserva.getDataCheckIn())) {
            throw new IllegalArgumentException("A data de check-out deve ser posterior à data de check-in");
        }
        
        if (reserva.getDataCheckOut().isEqual(reserva.getDataCheckIn())) {
            throw new IllegalArgumentException("O período de hospedagem deve ser de pelo menos 1 hora");
        }
    }

    public void deletar(Long id) {
        reservaRepository.deleteById(id);
    }

    public List<Reserva> listarPorHospede(Long idHospede) {
        return reservaRepository.findByHospedeId(idHospede);
    }

    public List<Reserva> listarPorHotel(Long idHotel) {
        return reservaRepository.findByHotelId(idHotel);
    }

    public List<Reserva> listarPorHospedeEHotel(Long idHospede, Long idHotel) {
        return reservaRepository.findByHospedeAndHotelId(idHospede, idHotel);
    }

    public void excluir(Long id) {
        reservaRepository.deleteById(id);
    }
}