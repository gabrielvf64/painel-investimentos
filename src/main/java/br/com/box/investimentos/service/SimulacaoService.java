package br.com.box.investimentos.service;

import br.com.box.investimentos.dto.request.SimulacaoRequest;
import br.com.box.investimentos.dto.response.ProdutoValidadoResponse;
import br.com.box.investimentos.dto.response.SimulacaoResponse;
import br.com.box.investimentos.entity.Produto;
import br.com.box.investimentos.entity.Simulacao;
import br.com.box.investimentos.mapper.SimulacaoMapper;
import br.com.box.investimentos.repository.SimulacaoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

import java.math.BigDecimal;
import java.util.List;

@ApplicationScoped
public class SimulacaoService {

    private final SimulacaoRepository simulacaoRepository;
    private final SimulacaoMapper simulacaoMapper;
    private final SimulacaoCalculator simulacaoCalculator;
    private final ProdutoService produtoService;

    public SimulacaoService(SimulacaoRepository simulacaoRepository, SimulacaoMapper simulacaoMapper,
                            SimulacaoCalculator simulacaoCalculator, ProdutoService produtoService) {
        this.simulacaoRepository = simulacaoRepository;
        this.simulacaoMapper = simulacaoMapper;
        this.simulacaoCalculator = simulacaoCalculator;
        this.produtoService = produtoService;
    }

    @Transactional
    public SimulacaoResponse criar(SimulacaoRequest request) {
        Produto produtoEntity = produtoService.buscarPorTipo(request.tipoProduto());

        ProdutoValidadoResponse produtoValidadoResponse = produtoService.toResponse(produtoEntity);

        BigDecimal rentabilidadeEfetiva = simulacaoCalculator.calcularRentabilidadeProporcional(
                produtoValidadoResponse.rentabilidade(), request.prazoMeses());

        BigDecimal valorFinal = simulacaoCalculator.calcularValorFinal(
                request.valor(), produtoValidadoResponse.rentabilidade(), request.prazoMeses());

        Simulacao simulacaoEntity = simulacaoMapper.toEntity(produtoEntity, request, valorFinal, rentabilidadeEfetiva);

        simulacaoRepository.persist(simulacaoEntity);

        return simulacaoMapper.toResponse(produtoValidadoResponse, valorFinal, rentabilidadeEfetiva,
                request.prazoMeses(), simulacaoEntity.getDataSimulacao());
    }

    @Transactional
    public List<SimulacaoResponse> listarTodas() {
        return simulacaoRepository.listAll()
                .stream()
                .map(simulacao -> {
                    var produtoResponse = produtoService.toResponse(simulacao.getProduto());

                    return simulacaoMapper.toResponse(
                            produtoResponse,
                            simulacao.getValorFinal(),
                            simulacao.getRentabilidadeEfetiva(),
                            simulacao.getPrazoMeses(),
                            simulacao.getDataSimulacao()
                    );
                })
                .toList();
    }
}
