package br.com.box.investimentos.enums;

import com.fasterxml.jackson.annotation.JsonValue;

public enum RiscoProduto {
    BAIXO("Baixo"),
    MEDIO("Médio"),
    ALTO("Alto");

    private final String descricao;

    RiscoProduto(String descricao) {
        this.descricao = descricao;
    }

    @JsonValue
    public String getDescricao() {
        return descricao;
    }
}