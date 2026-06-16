package br.com.etechoracio.ingresso.service;

import br.com.etechoracio.ingresso.dto.FilmeResponseDTO;
import br.com.etechoracio.ingresso.enums.SimNaoEnum;
import br.com.etechoracio.ingresso.mapper.FilmeMapper;
import br.com.etechoracio.ingresso.repository.SessaoRepository;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

public class SessaoService {
    @Autowired
    private SessaoRepository sessaoRepository;

    @Autowired
    private FilmeMapper sessaoMapper;

    public List<FilmeResponseDTO> findAll() {
        var filmes = sessaoRepository.findAll();
        return sessaoMapper.toResponseDTOList(filmes);
    }

    public List<FilmeResponseDTO> findEmCartaz() {
        var sessoes = sessaoRepository.findByEmCartaz(SimNaoEnum.S);
        return sessaoMapper.toResponseDTOList(sessoes);
    }
}
