package br.com.box.investimentos.factory;

import br.com.box.investimentos.dto.response.PerfilRiscoResponse;

public final class PerfilRiscoFactory {
    private PerfilRiscoFactory() {
    }

    public static PerfilRiscoResponse criarPerfilRiscoResponse(Long clienteId, String perfil, int pontuacao, String descricao) {
        return new PerfilRiscoResponse(clienteId, perfil, pontuacao, descricao);
    }
}
