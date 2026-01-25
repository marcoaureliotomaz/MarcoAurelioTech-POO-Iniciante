package org.example.composicao.conta;


import org.example.composicao.cliente.ClienteComposicao;

public class ContaCorrenteComposicao extends ContaBancariaComposicao {

    private double taxaSaque;

    public ContaCorrenteComposicao(String numeroConta,
                                   String numeroAgencia,
                                   ClienteComposicao titular,
                                   double saldoInicial,
                                   double taxaSaque) {

        super(numeroConta, numeroAgencia, titular, saldoInicial);
        this.taxaSaque = taxaSaque;
    }

    @Override
    public void sacar(double valor) {
        double total = valor + taxaSaque;
        super.sacar(total);
    }
}

