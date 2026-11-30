package br.com.box.investimentos.service;

import br.com.box.investimentos.dto.response.ProdutoResponse;
import br.com.box.investimentos.entity.Produto;
import br.com.box.investimentos.enums.PerfilRisco;
import br.com.box.investimentos.enums.RiscoProduto;
import br.com.box.investimentos.enums.TipoProduto;
import br.com.box.investimentos.exception.ProdutoNaoEncontradoException;
import br.com.box.investimentos.mapper.ProdutoMapper;
import br.com.box.investimentos.repository.ProdutoRepository;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;
import java.util.stream.Stream;

@ApplicationScoped
public class ProdutoService {

    private final ProdutoRepository produtoRepository;
    private final ProdutoMapper produtoMapper;
    private final PerfilRiscoService perfilRiscoService;
    private final InvestimentoService investimentoService;
    private final SimulacaoService simulacaoService;

    public ProdutoService(ProdutoRepository produtoRepository,
                          ProdutoMapper produtoMapper,
                          PerfilRiscoService perfilRiscoService,
                          InvestimentoService investimentoService,
                          SimulacaoService simulacaoService) {
        this.produtoRepository = produtoRepository;
        this.produtoMapper = produtoMapper;
        this.perfilRiscoService = perfilRiscoService;
        this.investimentoService = investimentoService;
        this.simulacaoService = simulacaoService;
    }

    public Produto buscarPorTipo(TipoProduto tipoProduto) {
        Produto produto = produtoRepository.findByTipo(tipoProduto);
        if (produto == null) {
            throw new ProdutoNaoEncontradoException("Produto não encontrado para tipo: " + tipoProduto);
        }
        return produto;
    }

    public Produto buscarPorId(Long produtoId) {
        Produto produto = produtoRepository.findById(produtoId);
        if (produto == null) {
            throw new ProdutoNaoEncontradoException("Produto não encontrado: " + produtoId);
        }
        return produto;
    }

    public List<ProdutoResponse> recomendarPorPerfil(Long clienteId) {
        PerfilRisco perfilRisco = perfilRiscoService.definirPerfil(clienteId);

        List<RiscoProduto> riscosHistoricoProduto = Stream.concat(
                investimentoService.obterRiscosPorCliente(clienteId).stream(),
                simulacaoService.obterRiscosPorCliente(clienteId).stream()
        ).distinct().toList();

        List<Produto> produtosRecomendados = produtoRepository.findAll().stream()
                .filter(produto -> recomendaProduto(produto.getRisco(), perfilRisco, riscosHistoricoProduto))
                .toList();

        if (produtosRecomendados.isEmpty()) {
            throw new ProdutoNaoEncontradoException("Nenhum produto encontrado para perfil: " + perfilRisco.getNome());
        }

        return produtosRecomendados.stream()
                .map(produtoMapper::toResponse)
                .toList();
    }

    private boolean recomendaProduto(RiscoProduto riscoProduto,
                                     PerfilRisco perfilCliente,
                                     List<RiscoProduto> riscosHistoricos) {
        return switch (perfilCliente) {
            case CONSERVADOR -> riscoProduto == RiscoProduto.BAIXO;
            case MODERADO -> riscoProduto == RiscoProduto.MEDIO || riscoProduto == RiscoProduto.BAIXO;
            case AGRESSIVO -> riscoProduto == RiscoProduto.ALTO || riscoProduto == RiscoProduto.MEDIO;
            default -> false;
        } || riscosHistoricos.contains(riscoProduto);
    }
}
