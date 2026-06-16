package br.com.etechoracio.ingresso.service;

import br.com.etechoracio.ingresso.mapper.SessaoMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SessaoService {

    @Autowired
    private SessaoMapper sessaoMapper;


}