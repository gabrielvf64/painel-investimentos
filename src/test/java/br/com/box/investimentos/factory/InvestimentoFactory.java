package br.com.box.investimentos.factory;

import br.com.box.investimentos.dto.request.InvestimentoRequest;
import br.com.box.investimentos.dto.response.InvestimentoResponse;
import br.com.box.investimentos.entity.Cliente;
import br.com.box.investimentos.entity.Investimento;
import br.com.box.investimentos.entity.Produto;

import java.math.BigDecimal;
import java.time.LocalDate;

public final class InvestimentoFactory {
    private InvestimentoFactory() {
    }

    public static InvestimentoRequest criarInvestimentoRequestValido() {
        return new InvestimentoRequest(1L, 10L, BigDecimal.valueOf(5000), LocalDate.now().toString());
    }

    public static InvestimentoRequest criarInvestimentoRequestInvalido() {
        return new InvestimentoRequest(null, null, BigDecimal.valueOf(-1000), null);
    }

    public static Investimento criarInvestimento(Cliente cliente, Produto produto) {
        Investimento investimento = new Investimento(cliente, produto, BigDecimal.valueOf(5000), LocalDate.now().toString());
        investimento.setId(200L);
        return investimento;
    }

    public static Investimento criarInvestimentoComValor(BigDecimal valor, Produto produto) {
        Investimento investimento = new Investimento(ClienteFactory.criarClienteValido(), produto, valor, LocalDate.now().toString());
        investimento.setId(300L);
        return investimento;
    }

    public static InvestimentoResponse criarInvestimentoResponse() {
        Produto produto = ProdutoFactory.criarProdutoValido();
        return new InvestimentoResponse(
                200L,
                produto.getTipo().name(),
                BigDecimal.valueOf(5000),
                produto.getRentabilidade(),
                LocalDate.now().toString()
        );
    }
}
