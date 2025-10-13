package br.com.sistema_cobranca;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class SistemaCobrancaApplication {

	public static void main(String[] args) {
		SpringApplication.run(SistemaCobrancaApplication.class, args);
	}

}
