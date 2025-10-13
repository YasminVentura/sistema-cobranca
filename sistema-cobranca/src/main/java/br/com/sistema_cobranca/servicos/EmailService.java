package br.com.sistema_cobranca.servicos;

import br.com.sistema_cobranca.entidades.Devedor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private final JavaMailSender mailSender;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void enviarEmail(Devedor devedor) {
        SimpleMailMessage msg = new SimpleMailMessage();
        msg.setFrom("agiota-api@company.com");
        msg.setTo(devedor.getEmail());
        msg.setSubject("Cobrança de Dívida");
        msg.setText(this.gerarMensagem(devedor));
        mailSender.send(msg);
    }

    private String gerarMensagem(Devedor devedor) {
        return String.format("Olá, %s! \n" +
                        "Sua dívida de R$ %.2f venceu em (%s) \n" +
                        "Favor regularizar o pagamento o quanto antes\n\n" +
                        "Atenciosamente,\nAgiota",
                devedor.getNome(),
                devedor.getValorDivida(),
                devedor.getDataVencimento());
    }
}
