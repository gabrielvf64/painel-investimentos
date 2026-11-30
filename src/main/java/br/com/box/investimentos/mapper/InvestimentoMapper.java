package br.com.box.investimentos.mapper;

import br.com.box.investimentos.dto.response.InvestimentoResponse;
import br.com.box.investimentos.entity.Investimento;
import jakarta.enterprise.context.ApplicationScoped;

import java.math.RoundingMode;

@ApplicationScoped
public class InvestimentoMapper {

    public static InvestimentoResponse toResponse(Investimento investimento) {
        return new InvestimentoResponse(
                investimento.getId(),
                investimento.getProduto().getTipo().getDescricao(),
                investimento.getValor().setScale(2, RoundingMode.HALF_UP),
                investimento.getProduto().getRentabilidade().setScale(2, RoundingMode.HALF_UP),
                investimento.getData()
        );
    }
}
