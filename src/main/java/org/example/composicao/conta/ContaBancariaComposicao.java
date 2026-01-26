package org.example.composicao.conta;

import org.example.composicao.cliente.ClienteComposicao;

public class ContaBancariaComposicao {

    protected String numeroConta;
    protected String numeroAgencia;
    protected ClienteComposicao titular;
    protected double saldo;

    public ContaBancariaComposicao(String numeroConta,
                                   String numeroAgencia,
                                   ClienteComposicao titular,
                                   double saldoInicial) {

        if (saldoInicial < 0) {
            throw new IllegalArgumentException("Saldo inicial não pode ser negativo");
        }

        this.numeroConta = numeroConta;
        this.numeroAgencia = numeroAgencia;
        this.titular = titular;
        this.saldo = saldoInicial;
    }

    public void depositar(double valor) {
        if (valor <= 0) {
            throw new IllegalArgumentException("Valor de depósito inválido");
        }
        saldo += valor;
    }

    public void sacar(double valor) {
        if (valor <= 0) {
            throw new IllegalArgumentException("Valor de saque inválido");
        }
        if (valor > saldo) {
            throw new IllegalStateException("Saldo insuficiente");
        }
        saldo -= valor;
    }

    public double getSaldo() {
        return saldo;
    }

    public String getNumeroConta() {
        return numeroConta;
    }

    public String getNumeroAgencia() {
        return numeroAgencia;
    }

    public ClienteComposicao getTitular() {
        return titular;
    }
}
