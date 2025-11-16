package br.com.box.investimentos.service;

import br.com.box.investimentos.dto.request.InvestimentoRequest;
import br.com.box.investimentos.dto.response.InvestimentoResponse;
import br.com.box.investimentos.entity.Investimento;
import br.com.box.investimentos.entity.Produto;
import br.com.box.investimentos.mapper.InvestimentoMapper;
import br.com.box.investimentos.repository.InvestimentoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

import java.util.List;

@ApplicationScoped
public class InvestimentoService {

    private final InvestimentoRepository investimentoRepository;
    private final ProdutoService produtoService;

    public InvestimentoService(InvestimentoRepository investimentoRepository,
                               ProdutoService produtoService) {
        this.investimentoRepository = investimentoRepository;
        this.produtoService = produtoService;

    }

    @Transactional
    public InvestimentoResponse realizarInvestimento(InvestimentoRequest request) {
        Produto produto = produtoService.buscarPorId(request.produtoId());

        Investimento investimento = new Investimento(
                request.clienteId(),
                produto,
                request.valor(),
                request.data()
        );

        investimentoRepository.persist(investimento);
        return InvestimentoMapper.toResponse(investimento);
    }

    public List<InvestimentoResponse> listarPorCliente(Long clienteId) {
        List<Investimento> investimentos = investimentoRepository.findByClienteId(clienteId);
        return investimentos.stream()
                .map(InvestimentoMapper::toResponse)
                .toList();
    }
}
