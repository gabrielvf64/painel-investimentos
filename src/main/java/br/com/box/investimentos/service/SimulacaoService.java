package br.com.box.investimentos.service;

import br.com.box.investimentos.dto.request.SimulacaoRequest;
import br.com.box.investimentos.dto.response.ProdutoValidadoResponse;
import br.com.box.investimentos.dto.response.ResultadoSimulacaoResponse;
import br.com.box.investimentos.dto.response.SimulacaoResponse;
import br.com.box.investimentos.enums.PerfilRisco;
import br.com.box.investimentos.mapper.SimulacaoMapper;
import br.com.box.investimentos.repository.SimulacaoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

import java.math.BigDecimal;
import java.time.Instant;

@ApplicationScoped
public class SimulacaoService {

    private final SimulacaoRepository repository;
    private final SimulacaoMapper mapper;

    public SimulacaoService(SimulacaoRepository repository, SimulacaoMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Transactional
    public SimulacaoResponse criar(SimulacaoRequest request) {

        // seria a chamada externa do hackathon
        ProdutoValidadoResponse produtoMockado = new ProdutoValidadoResponse(
                101L,
                "CDB Caixa 2026",
                request.tipoProduto(),
                BigDecimal.valueOf(0.12),
                PerfilRisco.Baixo
        );

        BigDecimal valorFinal = request.valor()
                .multiply(BigDecimal.ONE.add(produtoMockado.rentabilidade()));

        ResultadoSimulacaoResponse resultadoSimulacao = new ResultadoSimulacaoResponse(
                valorFinal, produtoMockado.rentabilidade(), request.prazoMeses());

        return new SimulacaoResponse(produtoMockado, resultadoSimulacao, Instant.now());
    }
}
