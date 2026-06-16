package br.com.etechoracio.ingresso.dto;

import java.time.LocalDate;
import java.time.LocalTime;

public record SessaoResponseDTO(
        Long id,
        LocalDate data,
        LocalTime horario,
        Double preco,
        String sala,
        Long filme
) {
}
