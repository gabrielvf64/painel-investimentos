package br.com.box.investimentos.service;

import br.com.box.investimentos.dto.response.PeriodoResponse;
import br.com.box.investimentos.dto.response.ServicosResponse;
import br.com.box.investimentos.dto.response.TelemetriaResponse;
import br.com.box.investimentos.entity.Telemetria;
import br.com.box.investimentos.repository.TelemetriaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@ApplicationScoped
public class TelemetriaService {

    private final TelemetriaRepository repository;

    public TelemetriaService(TelemetriaRepository repository) {
        this.repository = repository;
    }

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    @Transactional
    public void registrarChamada(String nomeServico, int tempoRespostaMs) {
        repository.persist(new Telemetria(nomeServico, tempoRespostaMs,
                LocalDateTime.now().format(FORMATTER)));
    }

    public TelemetriaResponse obterTelemetria(LocalDate inicio, LocalDate fim) {
        String inicioFormatada = inicio.atStartOfDay().format(FORMATTER);
        String fimFormatada = fim.plusDays(1).atStartOfDay().format(FORMATTER);

        List<Object[]> resultados = repository.obterAgregadoPorPeriodo(inicioFormatada, fimFormatada);

        List<ServicosResponse> servicos = resultados.stream()
                .map(r -> new ServicosResponse(
                        (String) r[0],
                        (Long) r[1],
                        (Double) r[2]
                ))
                .toList();

        PeriodoResponse periodo = new PeriodoResponse(inicio.toString(), fim.toString());

        return new TelemetriaResponse(servicos, periodo);
    }
}
