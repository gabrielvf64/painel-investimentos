package br.com.box.investimentos.mapper;

import br.com.box.investimentos.dto.request.SimulacaoRequest;
import br.com.box.investimentos.dto.response.ProdutoValidadoResponse;
import br.com.box.investimentos.dto.response.ResultadoSimulacaoResponse;
import br.com.box.investimentos.dto.response.SimulacaoResponse;
import br.com.box.investimentos.entity.Produto;
import br.com.box.investimentos.entity.Simulacao;
import jakarta.enterprise.context.ApplicationScoped;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@ApplicationScoped
public class SimulacaoMapper {

    public Simulacao toEntity(Produto produto,
                              SimulacaoRequest request,
                              BigDecimal valorFinal,
                              BigDecimal rentabilidadeEfetiva) {

        return new Simulacao(
                request.clienteId(),
                request.valor(),
                request.prazoMeses(),
                produto,
                valorFinal,
                rentabilidadeEfetiva,
                LocalDateTime.now().toString()
        );
    }

    public SimulacaoResponse toResponse(ProdutoValidadoResponse produto,
                                        BigDecimal valorFinal,
                                        BigDecimal rentabilidadeEfetiva,
                                        int prazoMeses,
                                        String dataSimulacao) {

        ResultadoSimulacaoResponse resultado = new ResultadoSimulacaoResponse(
                valorFinal,
                rentabilidadeEfetiva,
                prazoMeses
        );

        return new SimulacaoResponse(produto, resultado, dataSimulacao);
    }
}
