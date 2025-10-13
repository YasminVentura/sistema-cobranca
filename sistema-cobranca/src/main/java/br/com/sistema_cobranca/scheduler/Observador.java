package br.com.sistema_cobranca.scheduler;

import br.com.sistema_cobranca.entidades.Devedor;
import br.com.sistema_cobranca.servicos.DevedorServico;
import br.com.sistema_cobranca.servicos.EmailService;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Component
public class Observador {

    private final DevedorServico devedorServico;
    private final EmailService emailService;

    private static final Logger logger = LoggerFactory.getLogger(Observador.class);

    public Observador(DevedorServico devedorServico, EmailService emailService) {
        this.devedorServico = devedorServico;
        this.emailService = emailService;
    }

    @Async
    @Scheduled(fixedRate = 10000)
    public void verificarVencimentos() {
        LocalDate hoje = LocalDate.now();
        logger.info("Executando verificação de vencimentos em {}", hoje);
        List<Devedor> vencidos = devedorServico.buscarVencidos(hoje);

        if (!vencidos.isEmpty()) {
            for (Devedor d : vencidos) {
                emailService.enviarEmail(d);
            }
        }
    }
}
