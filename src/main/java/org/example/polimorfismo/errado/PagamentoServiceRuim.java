package org.example.polimorfismo.errado;

public class PagamentoServiceRuim {

    public void processar(PagamentoDTO pagamento) {
        System.out.println("Iniciando Pagamento...");
        if (pagamento.getTipo() == TipoPagamento.PIX) {
            System.out.println("Processando PIX no valor de "+ pagamento.getValor());
        } else if (pagamento.getTipo() == TipoPagamento.CARTAO) {
            System.out.println("Processando Cartão no valor de "+ pagamento.getValor());
        } else if (pagamento.getTipo() == TipoPagamento.BOLETO) {
            System.out.println("Gerando Boleto no valor de "+ pagamento.getValor());
        } else {
            throw new IllegalArgumentException("Tipo de pagamento inválido: " + pagamento.getTipo());
        }
        System.out.println("Finaizando Pagamento...");
    }
}
