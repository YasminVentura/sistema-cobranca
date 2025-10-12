package br.com.sistema_cobranca.controladores.dto;

import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record UpDataVencimentoDTO(
        @NotNull
        LocalDate dataVencimento) {
}
