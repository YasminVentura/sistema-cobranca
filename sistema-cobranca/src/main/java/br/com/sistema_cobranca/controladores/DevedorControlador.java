package br.com.sistema_cobranca.controladores;

import br.com.sistema_cobranca.controladores.dto.DevedorDTO;
import br.com.sistema_cobranca.controladores.dto.UpDataVencimentoDTO;
import br.com.sistema_cobranca.entidades.Devedor;
import br.com.sistema_cobranca.servicos.DevedorServico;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("devedores")
public class DevedorControlador {

    private final DevedorServico devedorServico;

    public DevedorControlador(DevedorServico devedorServico) {
        this.devedorServico = devedorServico;
    }

    @PostMapping
    public ResponseEntity<Devedor> criarDevedor (@RequestBody @Valid DevedorDTO devedor){
        return ResponseEntity.status(HttpStatus.CREATED).body(devedorServico.registrarDevedor(devedor));
    }

    @GetMapping("todos")
    public ResponseEntity<List<Devedor>> listarDevedores(){
        return ResponseEntity.ok(devedorServico.buscarTodosDevedores());
    }

    @PatchMapping("{nomeDevedor}")
    public ResponseEntity<?> atualizarDataVencimento(@PathVariable String nomeDevedor, @RequestBody @Valid UpDataVencimentoDTO dataVencimento){
        return devedorServico.atualizarDataVencimento(nomeDevedor, dataVencimento);
    }
}
