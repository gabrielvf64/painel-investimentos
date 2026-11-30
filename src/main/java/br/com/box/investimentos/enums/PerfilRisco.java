package br.com.box.investimentos.enums;

import com.fasterxml.jackson.annotation.JsonValue;

public enum PerfilRisco {
    CONSERVADOR("Conservador", "Perfil com foco em segurança e liquidez, baixa movimentação e aversão a risco."),
    MODERADO("Moderado", "Perfil equilibrado entre segurança e rentabilidade."),
    AGRESSIVO("Agressivo", "Perfil que busca alta rentabilidade e aceita maior risco e volatilidade."),
    NAO_CLASSIFICADO("Não classificado", "Perfil não classificado.");

    private final String nome;
    private final String descricao;

    PerfilRisco(String nome, String descricao) {
        this.nome = nome;
        this.descricao = descricao;
    }

    @JsonValue
    public String getNome() {
        return nome;
    }

    public String getDescricao() {
        return descricao;
    }
}
