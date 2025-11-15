package br.com.box.investimentos.entity;

import br.com.box.investimentos.enums.TipoProduto;

import java.math.BigDecimal;

public class Simulacao {
    private Long id;

    Long clienteId;
    BigDecimal valor;
    Integer prazoMeses;
    TipoProduto tipoProduto;

    public Simulacao() {
    }

    public Simulacao(Long clienteId, BigDecimal valor, Integer prazoMeses, TipoProduto tipoProduto) {
        this.clienteId = clienteId;
        this.valor = valor;
        this.prazoMeses = prazoMeses;
        this.tipoProduto = tipoProduto;
    }
}
