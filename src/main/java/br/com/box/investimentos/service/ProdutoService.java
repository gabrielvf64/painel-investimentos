package br.com.box.investimentos.service;

import br.com.box.investimentos.dto.response.ProdutoValidadoResponse;
import br.com.box.investimentos.entity.Produto;
import br.com.box.investimentos.enums.PerfilRisco;
import br.com.box.investimentos.enums.TipoProduto;
import br.com.box.investimentos.exception.ProdutoNaoEncontradoException;
import br.com.box.investimentos.repository.ProdutoRepository;
import jakarta.enterprise.context.ApplicationScoped;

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

    public ProdutoValidadoResponse toResponse(Produto produto) {
        return new ProdutoValidadoResponse(
                produto.getId(),
                produto.getNome(),
                produto.getTipo(),
                produto.getRentabilidade(),
                PerfilRisco.valueOf(produto.getRisco())
        );
    }
}
