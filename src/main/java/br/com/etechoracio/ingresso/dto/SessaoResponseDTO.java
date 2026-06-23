package br.com.etechoracio.ingresso.dto;

import java.time.LocalTime;

public record SessaoResponseDTO(
        String sala,
        LocalTime horaSe,
        Double preco
) {
}
