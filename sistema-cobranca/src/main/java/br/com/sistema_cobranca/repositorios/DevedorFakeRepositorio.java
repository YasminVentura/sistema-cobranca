package br.com.sistema_cobranca.repositorios;

import br.com.sistema_cobranca.entidades.Devedor;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class DevedorFakeRepositorio {

    private final List<Devedor> devedores = new ArrayList<>();

    public void adicionar(Devedor devedor) {
        devedores.add(devedor);
    }

    public List<Devedor> listarDevedores() {
        return devedores;
    }
}
