package br.com.box.investimentos.dto.response;

public record ServicosResponse(String nome,
                               long quantidadeChamadas,
                               double mediaTempoRespostaMs) {
}
