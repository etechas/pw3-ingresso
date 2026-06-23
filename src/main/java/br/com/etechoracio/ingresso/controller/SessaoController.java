package br.com.etechoracio.ingresso.controller;

import br.com.etechoracio.ingresso.dto.FilmeResponseDTO;
import br.com.etechoracio.ingresso.dto.SessaoResponseDTO;
import br.com.etechoracio.ingresso.service.SessaoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

public class SessaoController {
    @Autowired
    private SessaoService sessaoService;

    @GetMapping
    public List<SessaoResponseDTO> findAll(){ return sessaoService.findAll();}

}
