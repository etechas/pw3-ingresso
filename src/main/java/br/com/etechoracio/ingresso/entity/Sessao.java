package br.com.etechoracio.ingresso.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;

@Table(name = "TBL_SESSAO")
@Getter
@Setter
@Entity
public class Sessao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_SESSAO")
    private Long Id;

    @Column(name = "DT_DATA")
    private LocalDate Data;

    @Column(name = "HR_HORARIO")
    private LocalTime Hora;

    @Column(name = "PR_PRECO")
    private Double Preco;

    @Column(name = "TX_SALA")
    private String sala;

    @ManyToOne
    @JoinColumn(name = "ID_FILME")
    private Filme Id_Filme;
}
