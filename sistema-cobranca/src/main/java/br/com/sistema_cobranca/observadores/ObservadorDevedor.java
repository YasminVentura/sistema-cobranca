package br.com.sistema_cobranca.observadores;

import br.com.sistema_cobranca.entidades.Devedor;

public interface ObservadorDevedor {
    void notificar(Devedor devedor);
}