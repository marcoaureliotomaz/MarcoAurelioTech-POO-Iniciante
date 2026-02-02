package org.example.polimorfismo.errado;

import org.example.polimorfismo.errado.TipoPagamento;

import java.math.BigDecimal;

public class PagamentoDTO {
    private final TipoPagamento tipo;
    private final BigDecimal valor;

    public PagamentoDTO(TipoPagamento tipo, BigDecimal valor) {
        this.tipo = tipo;
        this.valor = valor;
    }

    public TipoPagamento getTipo() {
        return tipo;
    }

    public BigDecimal getValor() {
        return valor;
    }
}
