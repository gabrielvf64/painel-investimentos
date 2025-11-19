package br.com.box.investimentos.repository;

import br.com.box.investimentos.entity.Investimento;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;

@ApplicationScoped
public class InvestimentoRepository implements PanacheRepository<Investimento> {

    public List<Investimento> findByClienteId(Long clienteId) {
        return find("cliente.id", clienteId).list();
    }
}
