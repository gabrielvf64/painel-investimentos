package br.com.box.investimentos.mapper;

import br.com.box.investimentos.dto.request.SimulacaoRequest;
import br.com.box.investimentos.entity.Simulacao;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class SimulacaoMapper {

    public Simulacao converterParaEntidade(SimulacaoRequest request) {
        return new Simulacao(request.clienteId(),
                request.valor(),
                request.prazoMeses(),
                request.tipoProduto()
        );
    }
}
