package br.com.etechoracio.ingresso.dto;

import java.time.LocalDate;
import java.time.LocalTime;

public record SessaoResponseDTO(

        Long id,
        LocalDate Data,
        LocalTime Hora,
        Double Preco,
        String sala,
        Long Id_Filme
        ){

}
