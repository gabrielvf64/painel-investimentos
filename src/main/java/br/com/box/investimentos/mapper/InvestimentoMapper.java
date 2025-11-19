package br.com.box.investimentos.mapper;

import br.com.box.investimentos.dto.response.InvestimentoResponse;
import br.com.box.investimentos.entity.Investimento;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class InvestimentoMapper {

    public static InvestimentoResponse toResponse(Investimento investimento) {
        return new InvestimentoResponse(
                investimento.getId(),
                investimento.getProduto().getTipo().getDescricao(),
                investimento.getValor(),
                investimento.getProduto().getRentabilidade(),
                investimento.getData()
        );
    }
}
