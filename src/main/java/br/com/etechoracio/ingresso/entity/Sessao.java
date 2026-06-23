package br.com.etechoracio.ingresso.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Date;
@Getter
@Setter
@Entity
@Table(name = "TBL_SESSAO")
public class Sessao {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_SE")
    private Long id;

    @Column(name = "DT_SE")
    private LocalDate data;

    @Column(name = "HORA_SE")
    private java.time.LocalTime horaSe;


    @ManyToOne
    @JoinColumn(name = "ID_FILME")
    private Filme filme;

    @Column(name = "PRECO_SE")
    private double preco;

    @Column(name = "SALA_SE")
    private String sala;
}
