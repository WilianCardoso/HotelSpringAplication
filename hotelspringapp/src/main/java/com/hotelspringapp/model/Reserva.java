package com.hotelspringapp.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
// comentario
@Entity
@Table(name = "reserva")
public class Reserva {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_reserva")
    private Long idReserva;

    @ManyToOne
    @JoinColumn(name = "id_hospede", nullable = false)
    private Hospede hospede;

    @ManyToOne
    @JoinColumn(name = "id_hotel", nullable = false)
    private Hotel hotel;

    @Column(nullable = false)
    private int andar;
    
    @Column(nullable = false)
    private int quarto;

    @Column(name = "data_check_in", nullable = false)
    private LocalDateTime dataCheckIn;

    @Column(name = "data_check_out", nullable = false)
    private LocalDateTime dataCheckOut;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private StatusReserva status;

    public enum StatusReserva {
        CONFIRMADA, CANCELADA, PENDENTE
    }

    // Getters e Setters
    public Long getIdReserva() {
        return idReserva;
    }

    public void setIdReserva(Long idReserva) {
        this.idReserva = idReserva;
    }

    public Hospede getHospede() {
        return hospede;
    }

    public void setHospede(Hospede hospede) {
        this.hospede = hospede;
    }

    public Hotel getHotel() {
        return hotel;
    }

    public void setHotel(Hotel hotel) {
        this.hotel = hotel;
    }

    public int getAndar() {
        return andar;
    }

    public void setAndar(int andar) {
        this.andar = andar;
    }

    public int getQuarto() {
        return quarto;
    }

    public void setQuarto(int quarto) {
        this.quarto = quarto;
    }

    public LocalDateTime getDataCheckIn() {
        return dataCheckIn;
    }

    public void setDataCheckIn(LocalDateTime dataCheckIn) {
        this.dataCheckIn = dataCheckIn;
        validarDatas();
    }

    public LocalDateTime getDataCheckOut() {
        return dataCheckOut;
    }

    public void setDataCheckOut(LocalDateTime dataCheckOut) {
        this.dataCheckOut = dataCheckOut;
        validarDatas();
    }

    public StatusReserva getStatus() {
        return status;
    }

    public void setStatus(StatusReserva status) {
        this.status = status;
    }
    
    public void setStatus(String status) {
        this.status = StatusReserva.valueOf(status.toUpperCase());
    }

    // Validação das datas
    private void validarDatas() {
        if (this.dataCheckOut != null && this.dataCheckIn != null) {
            if (this.dataCheckOut.isBefore(this.dataCheckIn)) {
                throw new IllegalArgumentException("A data de check-out deve ser posterior à data de check-in");
            }
            if (this.dataCheckOut.isEqual(this.dataCheckIn)) {
                throw new IllegalArgumentException("A data de check-out não pode ser igual à data de check-in");
            }
        }
    }
}