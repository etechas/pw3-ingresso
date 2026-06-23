package br.com.etechoracio.ingresso.service;

import br.com.etechoracio.ingresso.dto.FilmeResponseDTO;
import br.com.etechoracio.ingresso.dto.SessaoResponseDTO;
import br.com.etechoracio.ingresso.entity.Sessao;
import br.com.etechoracio.ingresso.enums.SimNaoEnum;
import br.com.etechoracio.ingresso.mapper.FilmeMapper;
import br.com.etechoracio.ingresso.mapper.SessaoMapper;
import br.com.etechoracio.ingresso.repository.SessaoRepository;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

public class SessaoService {
    @Autowired
    private SessaoRepository sessaoRepository;

    @Autowired
    private SessaoMapper sessaoMapper;

    public List<SessaoResponseDTO> findAll() {
        var sessoes = sessaoRepository.findAll();
        return sessaoMapper.toResponseDTOList(sessoes);
    }

    public List<SessaoResponseDTO> findEmCartaz() {
        var sessoes = sessaoRepository.findById();
        return sessaoMapper.toResponseDTOList(sessoes);
    }
}
