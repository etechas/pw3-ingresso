package br.com.etechoracio.ingresso.controller;

import br.com.etechoracio.ingresso.dto.SessaoResponseDTO;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

public class SessaoController {
    @GetMapping
    public List<SessaoResponseDTO> findAll()

}
