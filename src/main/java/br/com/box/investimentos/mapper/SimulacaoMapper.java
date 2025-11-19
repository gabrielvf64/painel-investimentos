package br.com.box.investimentos.mapper;

import br.com.box.investimentos.dto.request.SimulacaoRequest;
import br.com.box.investimentos.dto.response.ProdutoValidadoResponse;
import br.com.box.investimentos.dto.response.ResultadoSimulacaoResponse;
import br.com.box.investimentos.dto.response.SimulacaoHistoricoResponse;
import br.com.box.investimentos.dto.response.SimulacaoResponse;
import br.com.box.investimentos.entity.Cliente;
import br.com.box.investimentos.entity.Produto;
import br.com.box.investimentos.entity.Simulacao;
import jakarta.enterprise.context.ApplicationScoped;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;

@ApplicationScoped
public class SimulacaoMapper {

    private static final DateTimeFormatter ISO_Z = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss'Z'");

    public Simulacao toEntity(Cliente cliente,
                              Produto produto,
                              SimulacaoRequest request,
                              BigDecimal valorFinal,
                              BigDecimal rentabilidadeEfetiva) {

        return new Simulacao(
                cliente,
                request.valor(),
                request.prazoMeses(),
                produto,
                valorFinal,
                rentabilidadeEfetiva,
                getDataFormatada()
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

    public SimulacaoHistoricoResponse toHistorico(Simulacao simulacao) {
        return new SimulacaoHistoricoResponse(
                simulacao.getId(),
                simulacao.getCliente().getId(),
                simulacao.getProduto().getNome(),
                simulacao.getValor(),
                simulacao.getValorFinal(),
                simulacao.getPrazoMeses(),
                simulacao.getDataSimulacao()
        );
    }

    private static String getDataFormatada() {
        return LocalDateTime.now()
                .withNano(0)
                .atOffset(ZoneOffset.UTC)
                .format(ISO_Z);
    }
}
