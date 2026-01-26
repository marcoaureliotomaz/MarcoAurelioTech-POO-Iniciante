package org.example.composicao.conta;


import org.example.composicao.cliente.ClienteComposicao;

public class ContaPoupancaComposicao extends ContaBancariaComposicao {

    private double taxaRendimentoMensal;

    public ContaPoupancaComposicao(String numeroConta,
                                   String numeroAgencia,
                                   ClienteComposicao titular,
                                   double saldoInicial,
                                   double taxaRendimentoMensal) {

        super(numeroConta, numeroAgencia, titular, saldoInicial);
        this.taxaRendimentoMensal = taxaRendimentoMensal;
    }

    public void aplicarRendimento() {
        saldo += saldo * taxaRendimentoMensal;
    }
}

