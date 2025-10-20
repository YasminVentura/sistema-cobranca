package br.com.sistema_cobranca.servicos;

import br.com.sistema_cobranca.controladores.dto.DevedorDTO;
import br.com.sistema_cobranca.controladores.dto.UpDataVencimentoDTO;
import br.com.sistema_cobranca.controladores.mapper.DevedorMapper;
import br.com.sistema_cobranca.entidades.Devedor;
import br.com.sistema_cobranca.observadores.ObservadorDevedor;
import br.com.sistema_cobranca.repositorios.DevedorFakeRepositorio;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class DevedorServico {

    private final DevedorFakeRepositorio repositorio;
    private final DevedorMapper mapper;
    private final List<ObservadorDevedor> observadores = new ArrayList<>();

    public DevedorServico(DevedorFakeRepositorio repositorio, DevedorMapper mapper) {
        this.repositorio = repositorio;
        this.mapper = mapper;
    }

    public void adicionarObservador(ObservadorDevedor observador) {
        observadores.add(observador);
    }

    private void notificarObservadores(Devedor devedor) {
        for (ObservadorDevedor o : observadores) {
            o.notificar(devedor);
        }
    }

    public Devedor registrarDevedor(DevedorDTO dto) {
        Devedor entidade = mapper.paraEntidade(dto);
        repositorio.adicionar(entidade);
        notificarObservadores(entidade);
        return entidade;
    }

    public List<Devedor> buscarTodosDevedores() {
        return repositorio.listarDevedores();
    }

    public ResponseEntity<?> atualizarDataVencimento(String nomeDevedor, UpDataVencimentoDTO dto) {
        var devedores = repositorio.listarDevedores();

        for (Devedor d : devedores) {
            if (d.getNome().equalsIgnoreCase(nomeDevedor)) {
                d.setDataVencimento(dto.dataVencimento());
                notificarObservadores(d);
                return ResponseEntity.ok(d);
            }
        }

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Devedor não encontrado");
    }
}
