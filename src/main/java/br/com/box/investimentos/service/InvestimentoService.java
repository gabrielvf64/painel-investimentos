package br.com.box.investimentos.service;

import br.com.box.investimentos.dto.request.InvestimentoRequest;
import br.com.box.investimentos.dto.response.InvestimentoResponse;
import br.com.box.investimentos.entity.Cliente;
import br.com.box.investimentos.entity.Investimento;
import br.com.box.investimentos.entity.Produto;
import br.com.box.investimentos.enums.RiscoProduto;
import br.com.box.investimentos.mapper.InvestimentoMapper;
import br.com.box.investimentos.repository.InvestimentoRepository;
import io.quarkus.logging.Log;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

import java.util.List;

@ApplicationScoped
public class InvestimentoService {

    private final InvestimentoRepository investimentoRepository;
    private final ProdutoService produtoService;
    private final ClienteService clienteService;

    public InvestimentoService(InvestimentoRepository investimentoRepository,
                               ProdutoService produtoService,
                               ClienteService clienteService) {
        this.investimentoRepository = investimentoRepository;
        this.produtoService = produtoService;
        this.clienteService = clienteService;
    }

    @Transactional
    public InvestimentoResponse realizarInvestimento(InvestimentoRequest request) {
        Cliente cliente = clienteService.buscarPorId(request.clienteId());

        Produto produto = produtoService.buscarPorId(request.produtoId());

        Investimento investimento = new Investimento(
                cliente,
                produto,
                request.valor(),
                request.data()
        );

        investimentoRepository.persist(investimento);

        Log.info("Investimento de ID " + investimento.getId() + " realizado para o cliente ID " + cliente.getId());

        clienteService.atualizarPerfil(cliente.getId());

        return InvestimentoMapper.toResponse(investimento);
    }

    public List<InvestimentoResponse> listarHistoricoPorCliente(Long clienteId) {
        List<Investimento> investimentos = investimentoRepository.findByClienteId(clienteId);
        return investimentos.stream()
                .map(InvestimentoMapper::toResponse)
                .toList();
    }

    public List<RiscoProduto> obterRiscosPorCliente(Long clienteId) {
        return investimentoRepository.findByClienteId(clienteId).stream()
                .map(investimento -> investimento.getProduto().getRisco())
                .distinct()
                .toList();
    }
}
