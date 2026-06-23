package br.com.etechoracio.ingresso.service;

import br.com.etechoracio.ingresso.dto.FilmeResponseDTO;
import br.com.etechoracio.ingresso.dto.SessaoResponseDTO;
import br.com.etechoracio.ingresso.entity.Filme;
import br.com.etechoracio.ingresso.enums.SimNaoEnum;
import br.com.etechoracio.ingresso.mapper.SessaoMapper;
import br.com.etechoracio.ingresso.repository.SessaoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

import static org.springframework.data.jpa.domain.AbstractPersistable_.id;

@Service
public class SessaoService {

    @Autowired
    private SessaoRepository sessaoRepository;

    @Autowired
    private SessaoMapper sessaoMapper;

    public List<SessaoResponseDTO> findAll() {
        var sessoes = sessaoRepository.findAll();
        return sessaoMapper.toResponseDTOList(sessoes);
    }

    public List<SessaoResponseDTO> findByFilme(Filme filme) {
        var sessoes = sessaoRepository.findByFilme(filme);
        return sessaoMapper.toResponseDTOList(sessoes);
    }

}
