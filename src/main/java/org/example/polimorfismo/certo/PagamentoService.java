package org.example.polimorfismo.certo;


import java.math.BigDecimal;

public class PagamentoService {

    public void processar(Pagamento pagamento, BigDecimal valor) {
        // O serviço não precisa saber se é Pix, Cartão ou Boleto.
        // Ele só confia no contrato (interface).
        pagamento.realizarPagamento(valor);
    }
}