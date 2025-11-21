package br.com.box.investimentos.factory;

import br.com.box.investimentos.dto.request.InvestimentoRequest;
import br.com.box.investimentos.dto.request.SimulacaoRequest;
import br.com.box.investimentos.dto.response.*;
import br.com.box.investimentos.entity.Cliente;
import br.com.box.investimentos.entity.Investimento;
import br.com.box.investimentos.entity.Produto;
import br.com.box.investimentos.entity.Simulacao;
import br.com.box.investimentos.enums.RiscoProduto;
import br.com.box.investimentos.enums.TipoProduto;

import java.math.BigDecimal;
import java.time.LocalDate;

public class TestDataFactory {

    public static SimulacaoRequest criarSimulacaoRequestValido() {
        return new SimulacaoRequest(1L, BigDecimal.valueOf(1000), 12, TipoProduto.CDB);
    }

    public static SimulacaoRequest criarSimulacaoRequestInvalido() {
        return new SimulacaoRequest(null, BigDecimal.valueOf(-1000), 0, null);
    }

    public static Cliente criarClienteValido() {
        Cliente cliente = new Cliente();
        cliente.setId(1L);
        return cliente;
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

    public static Simulacao criarSimulacao() {
        Simulacao simulacao = new Simulacao();
        simulacao.setDataSimulacao(LocalDate.now().toString());
        return simulacao;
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

    public static ResultadoSimulacaoResponse criarResultadoResponse() {
        return new ResultadoSimulacaoResponse(
                BigDecimal.valueOf(1050),
                BigDecimal.valueOf(0.05),
                12
        );
    }

    public static SimulacaoResponse criarSimulacaoResponse() {
        return new SimulacaoResponse(
                criarProdutoResponse(),
                criarResultadoResponse(),
                LocalDate.now().toString()
        );
    }

    public static SimulacaoHistoricoResponse criarHistoricoResponse() {
        return new SimulacaoHistoricoResponse(
                100L,
                1L,
                "CDB",
                BigDecimal.valueOf(1000),
                BigDecimal.valueOf(1050),
                12,
                LocalDate.now().toString()
        );
    }

    public static SimulacaoPorProdutoDiaResponse criarPorProdutoDiaResponse() {
        return new SimulacaoPorProdutoDiaResponse(
                "CDB",
                LocalDate.now(),
                5,
                1020.5
        );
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

    public static InvestimentoResponse criarInvestimentoResponse() {
        Produto produto = criarProdutoValido();
        return new InvestimentoResponse(
                200L,
                produto.getTipo().name(),
                BigDecimal.valueOf(5000),
                produto.getRentabilidade(),
                LocalDate.now().toString()
        );
    }
}
