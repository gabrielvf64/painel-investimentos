package br.com.box.investimentos.factory;

import br.com.box.investimentos.entity.Cliente;

public final class ClienteFactory {

    private ClienteFactory() {
    }

    public static Cliente criarClienteValido() {
        Cliente cliente = new Cliente();
        cliente.setId(1L);
        return cliente;
    }
}
