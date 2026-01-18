package org.example.heranca;


public class ContaPoupanca extends ContaBancaria {

    private double taxaRendimentoMensal;

    public ContaPoupanca(String numeroConta,
                         String numeroAgencia,
                         String titular,
                         double saldoInicial,
                         double taxaRendimentoMensal) {

        super(numeroConta, numeroAgencia, titular, saldoInicial);
        this.taxaRendimentoMensal = taxaRendimentoMensal;
    }

    public void aplicarRendimento() {
        saldo += saldo * taxaRendimentoMensal;
    }
}

