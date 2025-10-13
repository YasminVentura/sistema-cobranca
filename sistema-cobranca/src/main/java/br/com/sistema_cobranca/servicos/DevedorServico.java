package br.com.sistema_cobranca.servicos;

import br.com.sistema_cobranca.controladores.dto.DevedorDTO;
import br.com.sistema_cobranca.controladores.dto.UpDataVencimentoDTO;
import br.com.sistema_cobranca.controladores.mapper.DevedorMapper;
import br.com.sistema_cobranca.entidades.Devedor;
import br.com.sistema_cobranca.repositorios.DevedorFakeRepositorio;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class DevedorServico {

    private final DevedorFakeRepositorio devedorRepositorio;
    private final DevedorMapper devedorMapper;

    public DevedorServico(DevedorFakeRepositorio devedorRepositorio, DevedorMapper devedorMapper) {
        this.devedorRepositorio = devedorRepositorio;
        this.devedorMapper = devedorMapper;
    }

    public Devedor registrarDevedor(DevedorDTO dto) {
        var entidade = devedorMapper.paraEntidade(dto);
        devedorRepositorio.adicionar(entidade);

        return entidade;
    }

    public List<Devedor> buscarTodosDevedores() {
        return  devedorRepositorio.listarDevedores();
    }


    public ResponseEntity<?> atualizarDataVencimento(String nomeDevedor, UpDataVencimentoDTO dataVencimento) {
        var devedor = devedorRepositorio.atualizarDataVencimento(nomeDevedor, dataVencimento.dataVencimento());
        if (devedor != null) {
            return ResponseEntity.ok(devedor);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Devedor não encontrado");
        }
    }

    public List<Devedor> buscarVencidos(LocalDate dataAtual) {
        return devedorRepositorio.listarDevedores().stream()
                .filter(d -> d.getDataVencimento().isEqual(dataAtual))
                .toList();
    }
}
