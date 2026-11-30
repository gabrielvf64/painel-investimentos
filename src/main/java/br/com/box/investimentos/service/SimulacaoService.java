package br.com.box.investimentos.service;

import br.com.box.investimentos.dto.request.SimulacaoRequest;
import br.com.box.investimentos.dto.response.ProdutoResponse;
import br.com.box.investimentos.dto.response.SimulacaoHistoricoResponse;
import br.com.box.investimentos.dto.response.SimulacaoPorProdutoDiaResponse;
import br.com.box.investimentos.dto.response.SimulacaoResponse;
import br.com.box.investimentos.entity.Cliente;
import br.com.box.investimentos.entity.Produto;
import br.com.box.investimentos.entity.Simulacao;
import br.com.box.investimentos.enums.RiscoProduto;
import br.com.box.investimentos.mapper.ProdutoMapper;
import br.com.box.investimentos.mapper.SimulacaoMapper;
import br.com.box.investimentos.repository.SimulacaoRepository;
import io.quarkus.logging.Log;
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
    private final ClienteService clienteService;
    private final ProdutoMapper produtoMapper;

    public SimulacaoService(SimulacaoRepository simulacaoRepository,
                            SimulacaoMapper simulacaoMapper,
                            SimulacaoCalculator simulacaoCalculator,
                            ProdutoService produtoService,
                            ClienteService clienteService, ProdutoMapper produtoMapper) {
        this.simulacaoRepository = simulacaoRepository;
        this.simulacaoMapper = simulacaoMapper;
        this.simulacaoCalculator = simulacaoCalculator;
        this.produtoService = produtoService;
        this.clienteService = clienteService;
        this.produtoMapper = produtoMapper;
    }

    @Transactional
    public SimulacaoResponse simular(SimulacaoRequest request) {
        Cliente cliente = clienteService.buscarPorId(request.clienteId());

        Produto produto = produtoService.buscarPorTipo(request.tipoProduto());

        BigDecimal rentabilidadeEfetiva = simulacaoCalculator.calcularRentabilidadeProporcional(
                produto.getRentabilidade(), request.prazoMeses());

        BigDecimal valorFinal = simulacaoCalculator.calcularValorFinal(
                request.valor(), produto.getRentabilidade(), request.prazoMeses());

        Simulacao simulacao = simulacaoMapper.toEntity(cliente, produto, request, valorFinal, rentabilidadeEfetiva);

        simulacaoRepository.persist(simulacao);

        Log.info("Simulação com ID " + simulacao.getId() + " criada com sucesso para o cliente ID " + cliente.getId());

        clienteService.atualizarPerfil(cliente.getId());

        ProdutoResponse produtoResponse = produtoMapper.toResponse(produto);

        return simulacaoMapper.toResponse(produtoResponse, valorFinal, rentabilidadeEfetiva,
                request.prazoMeses(), simulacao.getDataSimulacao());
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

    public List<RiscoProduto> obterRiscosPorCliente(Long clienteId) {
        return simulacaoRepository.findByClienteId(clienteId).stream()
                .map(sim -> sim.getProduto().getRisco())
                .distinct()
                .toList();
    }

    LocalDate parseDate(String dataEmString) {
        if (dataEmString == null || dataEmString.isBlank()) {
            return null;
        }
        return LocalDate.parse(dataEmString.trim());
    }
}
