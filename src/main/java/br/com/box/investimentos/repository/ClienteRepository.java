package br.com.box.investimentos.repository;

import br.com.box.investimentos.entity.Cliente;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ClienteRepository implements PanacheRepository<Cliente> {

    public Cliente buscarPorEmail(String email) {
        return find("email", email).firstResult();
    }
}
