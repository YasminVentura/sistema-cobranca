package br.com.sistema_cobranca.entidades;

import java.time.LocalDate;

public class Devedor {

    private String nome;
    private String email;
    private double valorDivida;
    private LocalDate dataVencimento;

    public Devedor(String nome, String email, double valorDivida, LocalDate dataVencimento) {
        this.nome = nome;
        this.email = email;
        this.valorDivida = valorDivida;
        this.dataVencimento = dataVencimento;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public double getValorDivida() {
        return valorDivida;
    }

    public void setValorDivida(double valorDivida) {
        this.valorDivida = valorDivida;
    }

    public LocalDate getDataVencimento() {
        return dataVencimento;
    }

    public void setDataVencimento(LocalDate dataVencimento) {
        this.dataVencimento = dataVencimento;
    }

}
