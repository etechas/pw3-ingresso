package br.com.etechoracio.ingresso.mapper;

import br.com.etechoracio.ingresso.dto.SessaoResponseDTO;
import br.com.etechoracio.ingresso.entity.Filme;
import org.mapstruct.Mapper;

import java.util.List;
@Mapper(componentModel = "spring")
public interface SessaoMapper {

    List<SessaoResponseDTO> toResponseDTOList(List<Filme> entities);
}
