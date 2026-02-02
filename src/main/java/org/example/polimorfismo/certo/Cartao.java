package org.example.polimorfismo.certo;

import java.math.BigDecimal;

public class Cartao implements Pagamento {
    @Override
    public void realizarPagamento(BigDecimal valor) {
        System.out.println("Processando Cartão no valor de R$ " + valor);
    }
}
