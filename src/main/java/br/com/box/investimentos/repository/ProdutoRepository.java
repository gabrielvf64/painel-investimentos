package br.com.box.investimentos.repository;

import br.com.box.investimentos.entity.Produto;
import br.com.box.investimentos.enums.RiscoProduto;
import br.com.box.investimentos.enums.TipoProduto;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;

@ApplicationScoped
public class ProdutoRepository implements PanacheRepository<Produto> {

    public Produto findByTipo(TipoProduto tipo) {
        return find("tipo", tipo).firstResult();
    }

    public List<Produto> findByRisco(RiscoProduto risco) {
        return find("risco", risco.name()).list();
    }
}
