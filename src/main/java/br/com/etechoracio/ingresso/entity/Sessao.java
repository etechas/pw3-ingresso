package br.com.etechoracio.ingresso.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;

@Getter
@Setter
@Entity
@Table(name="TBL_SESSAO")
public class Sessao {
    @Id
    @Column(name = "ID")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "DATA_SESSAO")
    private LocalDate dataSessao;

    @Column(name = "HORARIO")
    private LocalTime horario;

    @JoinColumn(name = "ID_FILME")
    @Column(name = "ID_FILME")
    private Long filmeId;

    //@ManyToOne
    //@JoinColumn(name = "ID_FILME")
    //private Filme filme;

    @Column(name = "preco")
    private double preco;

    @Column(name = "sala")
    private String sala;
}
