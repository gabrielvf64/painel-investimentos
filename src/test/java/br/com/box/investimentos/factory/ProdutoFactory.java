package br.com.box.investimentos.factory;

import br.com.box.investimentos.dto.response.ProdutoResponse;
import br.com.box.investimentos.entity.Produto;
import br.com.box.investimentos.enums.RiscoProduto;
import br.com.box.investimentos.enums.TipoProduto;

import java.math.BigDecimal;

public final class ProdutoFactory {
    private ProdutoFactory() {
    }

    public static Produto criarProdutoValido() {
        Produto produto = new Produto();
        produto.setId(10L);
        produto.setNome("CDB Banco X");
        produto.setTipo(TipoProduto.CDB);
        produto.setRentabilidade(BigDecimal.valueOf(0.1));
        produto.setRisco(RiscoProduto.BAIXO);
        return produto;
    }

    public static Produto criarProdutoComRisco(RiscoProduto risco) {
        Produto produto = new Produto();
        produto.setId(30L);
        produto.setNome("Produto Teste " + risco.name());
        produto.setTipo(TipoProduto.LCI);
        produto.setRentabilidade(BigDecimal.valueOf(0.15));
        produto.setRisco(risco);
        return produto;
    }

    public static ProdutoResponse criarProdutoResponse() {
        return new ProdutoResponse(
                10L,
                "CDB Banco X",
                TipoProduto.CDB,
                BigDecimal.valueOf(0.1),
                RiscoProduto.BAIXO
        );
    }
}
