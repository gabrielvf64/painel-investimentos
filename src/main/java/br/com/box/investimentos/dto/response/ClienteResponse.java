package br.com.box.investimentos.dto.response;

public record ClienteResponse(
        Long id,
        String nome,
        String email
) {
}
