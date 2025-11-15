package br.com.box.investimentos.repository;

import br.com.box.investimentos.entity.Produto;
import br.com.box.investimentos.enums.TipoProduto;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ProdutoRepository implements PanacheRepository<Produto> {

    public Produto findByTipo(TipoProduto tipo) {
        return find("tipo", tipo).firstResult();
    }
}
