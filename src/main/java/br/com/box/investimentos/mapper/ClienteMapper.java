package br.com.box.investimentos.mapper;

import br.com.box.investimentos.dto.request.ClienteRequest;
import br.com.box.investimentos.dto.response.ClienteResponse;
import br.com.box.investimentos.entity.Cliente;
import br.com.box.investimentos.enums.PerfilRisco;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ClienteMapper {

    public Cliente toEntity(ClienteRequest request) {
        return new Cliente(
                request.nome(),
                request.email(),
                PerfilRisco.NAO_CLASSIFICADO
        );
    }

    public ClienteResponse toResponse(Cliente cliente) {
        return new ClienteResponse(
                cliente.getId(),
                cliente.getNome(),
                cliente.getEmail()
        );
    }
}
