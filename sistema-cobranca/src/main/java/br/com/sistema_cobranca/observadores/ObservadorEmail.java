package br.com.sistema_cobranca.observadores;

import java.time.LocalDate;

import org.springframework.stereotype.Component;

import br.com.sistema_cobranca.entidades.Devedor;
import br.com.sistema_cobranca.servicos.DevedorServico;
import br.com.sistema_cobranca.servicos.EmailService;

@Component
public class ObservadorEmail implements ObservadorDevedor {

    private final EmailService emailService;

    public ObservadorEmail(DevedorServico servico, EmailService emailService) {
        this.emailService = emailService;
        servico.adicionarObservador(this);
    }

    @Override
    public void notificar(Devedor devedor) {
        if (devedor.getDataVencimento().isEqual(LocalDate.now())) {
            emailService.enviarEmail(devedor);
        }
    }
}