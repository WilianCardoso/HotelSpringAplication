package com.hotelspringapp.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
public class HotelModel {

    @Id
    private Long id;

    private String nome;
    private String endereco;
    private String cidade;

    @OneToMany(mappedBy = "hotel", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ReservaModel> reservas = new ArrayList<>();

    // Construtores
    public HotelModel() {
    }

    public HotelModel(String nome, String endereco, String cidade) {
        this.nome = nome;
        this.endereco = endereco;
        this.cidade = cidade;
    }

    // Getters e Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public List<ReservaModel> getReservas() {
        return reservas;
    }

    public void setReservas(List<ReservaModel> reservas) {
        this.reservas = reservas;
    }

    // Métodos para adicionar/remover reservas
    public void adicionarReserva(ReservaModel reserva) {
        reservas.add(reserva);
        reserva.setHotel(this);
    }

    public void removerReserva(ReservaModel reserva) {
        reservas.remove(reserva);
        reserva.setHotel(null);
    }
}