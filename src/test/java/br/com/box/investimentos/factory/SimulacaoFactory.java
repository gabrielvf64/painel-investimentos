package br.com.box.investimentos.factory;

import br.com.box.investimentos.dto.request.SimulacaoRequest;
import br.com.box.investimentos.dto.response.ResultadoSimulacaoResponse;
import br.com.box.investimentos.dto.response.SimulacaoHistoricoResponse;
import br.com.box.investimentos.dto.response.SimulacaoPorProdutoDiaResponse;
import br.com.box.investimentos.dto.response.SimulacaoResponse;
import br.com.box.investimentos.entity.Simulacao;

import java.math.BigDecimal;
import java.time.LocalDate;

public final class SimulacaoFactory {
    private SimulacaoFactory() {
    }

    public static SimulacaoRequest criarSimulacaoRequestValido() {
        return new SimulacaoRequest(1L, BigDecimal.valueOf(1000), 12, ProdutoFactory.criarProdutoValido().getTipo());
    }

    public static SimulacaoRequest criarSimulacaoRequestInvalido() {
        return new SimulacaoRequest(null, BigDecimal.valueOf(-1000), 0, null);
    }

    public static Simulacao criarSimulacao() {
        Simulacao simulacao = new Simulacao();
        simulacao.setCliente(ClienteFactory.criarClienteValido());
        simulacao.setValor(BigDecimal.valueOf(1000)); // evita NPE
        simulacao.setProduto(ProdutoFactory.criarProdutoValido());
        simulacao.setDataSimulacao(LocalDate.now().toString());
        return simulacao;
    }

    public static Simulacao criarSimulacaoComValor(BigDecimal valor, br.com.box.investimentos.entity.Produto produto) {
        Simulacao simulacao = new Simulacao();
        simulacao.setCliente(ClienteFactory.criarClienteValido());
        simulacao.setValor(valor);
        simulacao.setProduto(produto);
        simulacao.setDataSimulacao(LocalDate.now().toString());
        return simulacao;
    }

    public static ResultadoSimulacaoResponse criarResultadoSimulacaoResponse() {
        return new ResultadoSimulacaoResponse(
                BigDecimal.valueOf(1050),
                BigDecimal.valueOf(0.05),
                12
        );
    }

    public static SimulacaoResponse criarSimulacaoResponse() {
        return new SimulacaoResponse(
                ProdutoFactory.criarProdutoResponse(),
                criarResultadoSimulacaoResponse(),
                LocalDate.now().toString()
        );
    }

    public static SimulacaoHistoricoResponse criarSimulacaoHistoricoResponse() {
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

    public static SimulacaoPorProdutoDiaResponse criarSimulacaoPorProdutoDiaResponse() {
        return new SimulacaoPorProdutoDiaResponse(
                "CDB",
                LocalDate.now(),
                5,
                1020.5
        );
    }
}
