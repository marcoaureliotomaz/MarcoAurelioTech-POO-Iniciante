package org.example.polimorfismo.certo;


import java.math.BigDecimal;

public class Pix implements Pagamento {
    @Override
    public void realizarPagamento(BigDecimal valor) {
        System.out.println("Processando PIX no valor de R$ " + valor);
    }
}
