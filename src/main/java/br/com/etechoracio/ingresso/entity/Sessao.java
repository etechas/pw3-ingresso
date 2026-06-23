package br.com.etechoracio.ingresso.entity;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "TBL_SESSAO")
public class Sessao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_SESSAO")
    private Long id;

    @Column(name = "DT_SESSAO")
    private LocalDate data;

    @Column(name = "HR_SESSAO")
    private LocalTime hora;


    @Column(name = "PRECO")
    private double preco;


    @Column(name = "SALA")
    private String sala;

    @ManyToOne
    @JoinTable(name = "TBL_FILME",
            joinColumns = @JoinColumn(name = "ID_FILME"),
            inverseJoinColumns = @JoinColumn(name = "ID_SESSAO"))
    private List<Filme> filme;
}
