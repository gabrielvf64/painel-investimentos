package br.com.box.investimentos.dto.response;

import br.com.box.investimentos.enums.PerfilRisco;
import br.com.box.investimentos.enums.TipoProduto;

import java.math.BigDecimal;

public record ProdutoValidadoResponse(
        Long id,
        String nome,
        TipoProduto tipo,
        BigDecimal rentabilidade,
        PerfilRisco risco
) {
}
