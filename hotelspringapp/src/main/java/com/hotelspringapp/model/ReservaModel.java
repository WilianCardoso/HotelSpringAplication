package com.hotelspringapp.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

@Entity
@Table(name = "Reserva")
public class ReservaModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idReserva") 
    private Long idReserva;

    @Column(nullable = false) 
    private LocalDate dataCheckIn;

    @Column(nullable = false) 
    private LocalDate dataCheckOut;

    @Enumerated(EnumType.STRING) 
    @Column(columnDefinition = "ENUM('Confirmada', 'Cancelada', 'Pendente') DEFAULT 'Pendente'")
    private StatusReserva status; // Novo campo adicionado para o status

    @ManyToOne
    @JoinColumn(name = "idHotel", nullable = false, referencedColumnName = "idHotel")
    private HotelModel hotel;

    @ManyToOne
    @JoinColumn(name = "idHospede", nullable = false, referencedColumnName = "idHospede")
    private HospedeModel hospede;

    // Enum para representar os status da reserva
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