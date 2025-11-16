package br.com.box.investimentos.enums;

import com.fasterxml.jackson.annotation.JsonValue;

public enum PerfilRisco {
    BAIXO("Baixo"),
    MEDIO("Médio"),
    ALTO("Alto");

    private final String descricao;

    PerfilRisco(String descricao) {
        this.descricao = descricao;
    }

    @JsonValue
    public String getDescricao() {
        return descricao;
    }
}