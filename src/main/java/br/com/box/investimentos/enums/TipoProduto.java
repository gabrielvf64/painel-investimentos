package br.com.box.investimentos.enums;

import com.fasterxml.jackson.annotation.JsonValue;

public enum TipoProduto {
    CDB("CDB"),
    LCI("LCI"),
    LCA("LCA"),
    TESOURO_DIRETO("Tesouro Direto"),
    FUNDO("Fundo");

    private final String descricao;

    TipoProduto(String descricao) {
        this.descricao = descricao;
    }

    @JsonValue
    public String getDescricao() {
        return descricao;
    }
}
