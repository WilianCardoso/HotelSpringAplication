package com.hotelspringapp.service;

import com.hotelspringapp.model.Reserva;
import com.hotelspringapp.repository.ReservaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ReservaService {

    @Autowired
    private ReservaRepository reservaRepository;

    @Autowired

    public List<Reserva> listarTodos() {
        return reservaRepository.findAll();
    }

    public Reserva buscarPorId(Long id) {
        return reservaRepository.findById(id).orElse(null);
    }

    public Reserva salvar(Reserva reserva) {
        if (reserva.getDataCheckOut().isBefore(reserva.getDataCheckIn())) {
            throw new IllegalArgumentException("Data de check-out não pode ser anterior ao check-in");
        }

        if (!verificarQuartoDisponivel(reserva.getHotel().getIdHotel(), reserva.getAndar(), reserva.getQuarto(),
                reserva.getDataCheckIn(), reserva.getDataCheckOut())) {
            throw new IllegalArgumentException("O quarto já está ocupado nesse período. Escolha outro.");
        }
        return reservaRepository.save(reserva);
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

    private boolean verificarQuartoDisponivel(Long idHotel, int andar, int quarto, LocalDateTime checkIn,
            LocalDateTime checkOut) {
        int reservasParaEsseQuarto = reservaRepository.countReservasParaQuarto(idHotel, andar, quarto, checkIn,
                checkOut);
        return reservasParaEsseQuarto == 0;
    }
}
