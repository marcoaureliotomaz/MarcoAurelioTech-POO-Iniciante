package org.example.polimorfismo.certo;


import java.math.BigDecimal;

public class Boleto implements Pagamento {
    @Override
    public void realizarPagamento (BigDecimal valor) {
        System.out.println("Gerando Boleto no valor de R$ " + valor);
    }
}
