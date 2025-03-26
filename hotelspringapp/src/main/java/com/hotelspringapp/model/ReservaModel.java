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

@Entity
@Table(name = "Reserva")
public class ReservaModel {

    @Id
     @Column(name = "idRederva")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idReserva;

    private LocalDate dataCheckIn;
    private LocalDate dataCheckOut;

    @ManyToOne
    @JoinColumn(name = "idHotel", nullable = false)
    private HotelModel hotel;

    @ManyToOne
    @JoinColumn(name = "idHospede", nullable = false)
    private HospedeModel hospede;

    // Construtores
    public ReservaModel() {
    }

    public ReservaModel(LocalDate dataCheckIn, LocalDate dataCheckOut, HotelModel hotel, HospedeModel hospede) {
        this.dataCheckIn = dataCheckIn;
        this.dataCheckOut = dataCheckOut;
        this.hotel = hotel;
        this.hospede = hospede;
    }

    // Getters e Setters
    public Long getIdRederva() {
        return idReserva;
    }

    public void setIdRederva(Long idRederva) {
        this.idReserva = idRederva;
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