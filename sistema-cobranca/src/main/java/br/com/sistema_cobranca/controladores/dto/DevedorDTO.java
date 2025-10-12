package br.com.sistema_cobranca.controladores.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record DevedorDTO (
        @NotNull
        String nome,
        @NotNull
        @Email(message = "Formato de email inválido")
        String email,
        @NotNull
        double valorDivida,
        @NotNull
        @Future(message = "Apenas datas futuras")
        LocalDate dataVencimento
){
}
