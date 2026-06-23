package br.com.etechoracio.ingresso.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;

@Getter
@Setter
@Entity

public class Sessao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_SESSAO")
    private Long id;

    @Column(name = "DATA")
    private LocalDate data;

    @Column(name = "HORARIO")
    private LocalTime horario;

    @Column(name = "PRECO")
    private Double preco;

    @Column(name = "SALA")
    private String sala;

    @ManyToOne
    @JoinColumn(name = "ID_FILME")
    private Filme filme;

}
