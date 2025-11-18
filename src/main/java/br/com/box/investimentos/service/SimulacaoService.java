package br.com.box.investimentos.service;

import br.com.box.investimentos.dto.request.SimulacaoRequest;
import br.com.box.investimentos.dto.response.ProdutoValidadoResponse;
import br.com.box.investimentos.dto.response.SimulacaoHistoricoResponse;
import br.com.box.investimentos.dto.response.SimulacaoPorProdutoDiaResponse;
import br.com.box.investimentos.dto.response.SimulacaoResponse;
import br.com.box.investimentos.entity.Produto;
import br.com.box.investimentos.entity.Simulacao;
import br.com.box.investimentos.mapper.SimulacaoMapper;
import br.com.box.investimentos.repository.SimulacaoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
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
    public SimulacaoResponse simular(SimulacaoRequest request) {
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
    public List<SimulacaoHistoricoResponse> listarTodas() {
        return simulacaoRepository.listAll()
                .stream()
                .map(simulacaoMapper::toHistorico)
                .toList();
    }

    public List<SimulacaoPorProdutoDiaResponse> listarPorProdutoDia(String dataInicioString,
                                                                    String dataFimString,
                                                                    String produto) {
        LocalDate dataInicio = parseDate(dataInicioString);
        LocalDate dataFim = parseDate(dataFimString);
        return simulacaoRepository.listarPorProdutoDia(dataInicio, dataFim, produto);
    }

    private LocalDate parseDate(String dataEmString) {
        if (dataEmString == null || dataEmString.isBlank()) {
            return null;
        }
        return LocalDate.parse(dataEmString.trim());
    }
}
