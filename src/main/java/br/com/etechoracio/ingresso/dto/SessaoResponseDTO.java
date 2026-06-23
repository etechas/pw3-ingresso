package br.com.etechoracio.ingresso.dto;

import br.com.etechoracio.ingresso.entity.Filme;
import br.com.etechoracio.ingresso.enums.CategoriaFilmeEnum;
import br.com.etechoracio.ingresso.enums.ClassificacaoIndicativaEnum;
import br.com.etechoracio.ingresso.enums.SimNaoEnum;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalTime;

public record SessaoResponseDTO(
        Long id,
        LocalDate data,
        LocalTime horario,
        Double preco,
        String sala,
        Filme filme
) {

}
