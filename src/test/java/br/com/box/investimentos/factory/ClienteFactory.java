package br.com.box.investimentos.factory;

import br.com.box.investimentos.dto.request.ClienteRequest;
import br.com.box.investimentos.dto.response.ClienteResponse;
import br.com.box.investimentos.entity.Cliente;
import br.com.box.investimentos.enums.PerfilRisco;

public final class ClienteFactory {

    private ClienteFactory() {}

    public static Cliente criarClienteValido() {
        Cliente cliente = new Cliente();
        cliente.setId(1L);
        cliente.setNome("Pedro");
        cliente.setEmail("pedro@email.com");
        cliente.setPerfilRisco(PerfilRisco.MODERADO);
        return cliente;
    }

    public static Cliente criarClienteComPerfil(PerfilRisco perfil) {
        Cliente cliente = criarClienteValido();
        cliente.setPerfilRisco(perfil);
        return cliente;
    }

    public static ClienteRequest criarClienteRequestValido() {
        return new ClienteRequest("Pedro", "pedro@email.com");
    }

    public static ClienteRequest criarClienteRequestComEmail(String email) {
        return new ClienteRequest("Pedro", email);
    }

    public static ClienteResponse criarClienteResponseValido() {
        Cliente cliente = criarClienteValido();
        return new ClienteResponse(cliente.getId(), cliente.getNome(), cliente.getEmail());
    }

    public static ClienteResponse criarClienteResponseComPerfil(PerfilRisco perfil) {
        Cliente cliente = criarClienteComPerfil(perfil);
        return new ClienteResponse(cliente.getId(), cliente.getNome(), cliente.getEmail());
    }
}
