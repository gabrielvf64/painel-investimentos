package br.com.box.investimentos.dto.response;

public record PerfilRiscoResponse(
        Long clienteId,
        String perfil,
        int pontuacao,
        String descricao
) {
}
