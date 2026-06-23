package br.com.etechoracio.ingresso.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;

@Getter
@Setter
@Entity
@Table(name = "TBL_SESSAO")
public class Sessao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_SA")
    private Integer Id;

    @Column(name = "DATA_SA")
    private LocalDate data;

    @Column(name = "HORARIO_SA")
    private LocalTime horario;

    @Column(name = "PRECO_SA")
    private Double preco;

    @Column(name = "ID_SA")
    private String sala;

    private Filme filme;

}
