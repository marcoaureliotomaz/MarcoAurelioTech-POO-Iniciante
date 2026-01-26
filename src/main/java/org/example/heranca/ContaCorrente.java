package org.example.heranca;


public class ContaCorrente extends ContaBancaria {

    private double taxaSaque;

    public ContaCorrente(String numeroConta,
                         String numeroAgencia,
                         String titular,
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

