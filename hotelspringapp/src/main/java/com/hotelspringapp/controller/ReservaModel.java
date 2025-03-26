package com.hotelspringapp.model;

import java.time.LocalDate;

import com.hotelspringapp.model.HospedeModel;
import com.hotelspringapp.model.HotelModel;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "Reserva")
public class ReservaModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idReserva") // Corrigido para corresponder ao banco de dados
    private Long idReserva;

    @Column(name = "dataCheckIn", nullable = false) // Nome exato da coluna
    private LocalDate dataCheckIn;

    @Column(name = "dataCheckOut", nullable = false) // Nome exato da coluna
    private LocalDate dataCheckOut;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", columnDefinition = "ENUM('Confirmada', 'Cancelada', 'Pendente') DEFAULT 'Pendente'")
    private StatusReserva status;

    @ManyToOne
    @JoinColumn(name = "idHospede", referencedColumnName = "idHospede", nullable = false)
    private HospedeModel hospede;

    @ManyToOne
    @JoinColumn(name = "idHotel", referencedColumnName = "idHotel", nullable = false)
    private HotelModel hotel;

    public enum StatusReserva {
        Confirmada, Cancelada, Pendente
    }

    // Construtores
    public ReservaModel() {
        this.status = StatusReserva.Pendente;
    }

    public ReservaModel(LocalDate dataCheckIn, LocalDate dataCheckOut, 
                       HotelModel hotel, HospedeModel hospede) {
        this.dataCheckIn = dataCheckIn;
        this.dataCheckOut = dataCheckOut;
        this.hotel = hotel;
        this.hospede = hospede;
        this.status = StatusReserva.Pendente;
    }

    // Getters e Setters
    public Long getIdReserva() {
        return idReserva;
    }

    public void setIdReserva(Long idReserva) {
        this.idReserva = idReserva;
    }

    public LocalDate getDataCheckIn() {
        return dataCheckIn;
    }

    public void setDataCheckIn(LocalDate dataCheckIn) {
        this.dataCheckIn = dataCheckIn;
    }

    public LocalDate getDataCheckOut() {
        return dataCheckOut;
    }

    public void setDataCheckOut(LocalDate dataCheckOut) {
        this.dataCheckOut = dataCheckOut;
    }

    public StatusReserva getStatus() {
        return status;
    }

    public void setStatus(StatusReserva status) {
        this.status = status;
    }

    public HotelModel getHotel() {
        return hotel;
    }

    public void setHotel(HotelModel hotel) {
        this.hotel = hotel;
    }

    public HospedeModel getHospede() {
        return hospede;
    }

    public void setHospede(HospedeModel hospede) {
        this.hospede = hospede;
    }
}