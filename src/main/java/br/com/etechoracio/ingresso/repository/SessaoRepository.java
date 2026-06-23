package br.com.etechoracio.ingresso.repository;


import br.com.etechoracio.ingresso.entity.Sessao;


import java.util.List;

public interface SessaoRepository {
    List<Sessao> findAll();

    List<Sessao> findById();
}
