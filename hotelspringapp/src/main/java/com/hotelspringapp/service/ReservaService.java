package com.hotelspringapp.service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hotelspringapp.model.Hotel;
import com.hotelspringapp.model.Reserva;
import com.hotelspringapp.repository.HotelRepository;
import com.hotelspringapp.repository.ReservaRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class ReservaService {

    @Autowired
    private ReservaRepository reservaRepository;

    @Autowired
    private HotelRepository hotelRepository;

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

        // Verifica se o quarto está disponível
        boolean quartoDisponivel = verificarQuartoDisponivel(
                reserva.getHotel().getIdHotel(),
                reserva.getAndar(),
                reserva.getQuarto(),
                reserva.getDataCheckIn(),
                reserva.getDataCheckOut());

        if (!quartoDisponivel) {
            throw new IllegalArgumentException("O quarto já está ocupado nesse período. Escolha outro.");
        }

        return reservaRepository.save(reserva);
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

    // Verifica se há disponibilidade no hotel para o período
    public boolean verificarDisponibilidadeHotel(Long idHotel, LocalDateTime checkIn, LocalDateTime checkOut) {
        // Obtém capacidade total do hotel (andares * quartos por andar)
        Hotel hotel = hotelRepository.findById(idHotel)
                .orElseThrow(() -> new EntityNotFoundException("Hotel não encontrado"));
        int capacidadeTotal = hotel.getAndar() * hotel.getQuarto();

        // Conta reservas ativas no período
        int reservasAtivas = reservaRepository.countReservasAtivasNoPeriodo(idHotel, checkIn, checkOut);

        return reservasAtivas < capacidadeTotal;
    }

    // Verifica se um andar específico está cheio
    public boolean verificarAndarDisponivel(Long idHotel, int andar, LocalDateTime checkIn, LocalDateTime checkOut) {
        Hotel hotel = hotelRepository.findById(idHotel)
                .orElseThrow(() -> new EntityNotFoundException("Hotel não encontrado"));

        // Verifica se o andar existe no hotel
        if (andar > hotel.getAndar() || andar < 1) {
            throw new IllegalArgumentException("Andar inválido");
        }

        // Calcula quantos quartos já estão reservados neste andar
        int quartosOcupados = reservaRepository.countQuartosOcupadosNoAndar(idHotel, andar, checkIn, checkOut);

        return quartosOcupados < hotel.getQuarto();
    }

    // Método completo de verificação
    public Map<String, Object> verificarDisponibilidadeCompleta(Long idHotel, int andar,
            LocalDateTime checkIn, LocalDateTime checkOut) {
        Map<String, Object> resultado = new HashMap<>();
        boolean hotelDisponivel = verificarDisponibilidadeHotel(idHotel, checkIn, checkOut);
        boolean andarDisponivel = verificarAndarDisponivel(idHotel, andar, checkIn, checkOut);

        resultado.put("hotelDisponivel", hotelDisponivel);
        resultado.put("andarDisponivel", andarDisponivel);
        resultado.put("quartosDisponiveisNoAndar",
                hotelDisponivel && andarDisponivel
                        ? calcularQuartosDisponiveisNoAndar(idHotel, andar, checkIn, checkOut)
                        : 0);

        return resultado;
    }

    private int calcularQuartosDisponiveisNoAndar(Long idHotel, int andar,
            LocalDateTime checkIn, LocalDateTime checkOut) {
        Hotel hotel = hotelRepository.findById(idHotel)
                .orElseThrow(() -> new EntityNotFoundException("Hotel não encontrado"));

        int quartosOcupados = reservaRepository.countQuartosOcupadosNoAndar(idHotel, andar, checkIn, checkOut);
        return hotel.getQuarto() - quartosOcupados;
    }

    public boolean verificarQuartoDisponivel(Long idHotel, int andar, int quarto, LocalDateTime checkIn,
            LocalDateTime checkOut) {
        int reservasParaEsseQuarto = reservaRepository.countReservasParaQuarto(idHotel, andar, quarto, checkIn,
                checkOut);
        return reservasParaEsseQuarto == 0; // Retorna true se não há reservas nesse quarto no período
    }

}