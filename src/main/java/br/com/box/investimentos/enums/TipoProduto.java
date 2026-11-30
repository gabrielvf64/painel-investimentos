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

    public boolean isTipicamenteLiquido() {
        return switch (this) {
            case TESOURO_DIRETO -> true;
            case CDB -> false;
            case LCI, LCA -> false;
            case FUNDO -> false;
        };
    }
}
