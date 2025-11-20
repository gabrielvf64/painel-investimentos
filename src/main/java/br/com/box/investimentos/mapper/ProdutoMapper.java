package br.com.box.investimentos.mapper;

import br.com.box.investimentos.dto.response.ProdutoValidadoResponse;
import br.com.box.investimentos.entity.Produto;
import br.com.box.investimentos.enums.RiscoProduto;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ProdutoMapper {

    public static ProdutoValidadoResponse toResponse(Produto produto) {
        return new ProdutoValidadoResponse(
                produto.getId(),
                produto.getNome(),
                produto.getTipo(),
                produto.getRentabilidade(),
                RiscoProduto.valueOf(produto.getRisco().getDescricao())
        );
    }
}
