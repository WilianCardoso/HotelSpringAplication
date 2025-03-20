package com.hotelspringapp.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "hospedes")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class HospedeModel {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private String documento;
    private String telefone;
}