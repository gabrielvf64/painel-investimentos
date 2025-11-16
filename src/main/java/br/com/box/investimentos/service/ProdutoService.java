package br.com.box.investimentos.service;

import br.com.box.investimentos.dto.response.ProdutoValidadoResponse;
import br.com.box.investimentos.entity.Produto;
import br.com.box.investimentos.enums.PerfilRisco;
import br.com.box.investimentos.enums.TipoProduto;
import br.com.box.investimentos.exception.PerfilInvalidoException;
import br.com.box.investimentos.exception.ProdutoNaoEncontradoException;
import br.com.box.investimentos.repository.ProdutoRepository;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;
import java.util.stream.Stream;

@ApplicationScoped
public class ProdutoService {

    private final ProdutoRepository produtoRepository;

    public ProdutoService(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    public Produto buscarPorTipo(TipoProduto tipoProduto) {
        Produto produto = produtoRepository.findByTipo(tipoProduto);
        if (produto == null) {
            throw new ProdutoNaoEncontradoException("Produto não encontrado para tipo: " + tipoProduto);
        }
        return produto;
    }

    public List<ProdutoValidadoResponse> recomendarPorPerfil(String perfilString) {
        PerfilRisco perfilRisco;
        try {
            perfilRisco = PerfilRisco.valueOf(perfilString.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new PerfilInvalidoException("Perfil inválido: " + perfilString);
        }

        List<Produto> produtos;
        switch (perfilRisco) {
            case BAIXO -> produtos = recomendarConservador();
            case MEDIO -> produtos = recomendarModerado();
            case ALTO -> produtos = recomendarAgressivo();
            default -> throw new PerfilInvalidoException("Perfil inválido: " + perfilString);
        }

        if (produtos.isEmpty()) {
            throw new ProdutoNaoEncontradoException("Nenhum produto encontrado para perfil: " + perfilRisco.getDescricao());
        }

        return produtos.stream()
                .map(this::toResponse)
                .toList();
    }

    public Produto buscarPorId(Long produtoId) {
        Produto produto = produtoRepository.findById(produtoId);
        if (produto == null) {
            throw new ProdutoNaoEncontradoException("Produto não encontrado: " + produtoId);
        }
        return produto;
    }

    private List<Produto> recomendarConservador() {
        return produtoRepository.findByRisco(PerfilRisco.BAIXO);
    }

    private List<Produto> recomendarModerado() {
        List<Produto> baixo = produtoRepository.findByRisco(PerfilRisco.BAIXO);
        List<Produto> medio = produtoRepository.findByRisco(PerfilRisco.MEDIO);
        return Stream.concat(baixo.stream(), medio.stream()).toList();
    }

    private List<Produto> recomendarAgressivo() {
        List<Produto> alto = produtoRepository.findByRisco(PerfilRisco.ALTO);
        List<Produto> medio = produtoRepository.findByRisco(PerfilRisco.MEDIO);
        return Stream.concat(alto.stream(), medio.stream()).toList();
    }

    public ProdutoValidadoResponse toResponse(Produto produto) {
        return new ProdutoValidadoResponse(
                produto.getId(),
                produto.getNome(),
                produto.getTipo(),
                produto.getRentabilidade(),
                PerfilRisco.valueOf(produto.getRisco().toUpperCase())
        );
    }
}
