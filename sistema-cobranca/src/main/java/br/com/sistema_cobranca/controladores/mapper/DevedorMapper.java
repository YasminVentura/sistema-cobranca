package br.com.sistema_cobranca.controladores.mapper;

import br.com.sistema_cobranca.controladores.dto.DevedorDTO;
import br.com.sistema_cobranca.entidades.Devedor;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface DevedorMapper {
    Devedor paraEntidade(DevedorDTO dto);
}
