package br.com.box.investimentos.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "telemetria")
public class Telemetria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nome_servico", nullable = false)
    private String nomeServico;

    @Column(name = "tempo_resposta_ms", nullable = false)
    private Integer tempoRespostaMs;

    @Column(name = "data_chamada", nullable = false)
    private String dataChamada;

    public Telemetria(String nomeServico, Integer tempoRespostaMs, String dataChamada) {
        this.nomeServico = nomeServico;
        this.tempoRespostaMs = tempoRespostaMs;
        this.dataChamada = dataChamada;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNomeServico() {
        return nomeServico;
    }

    public void setNomeServico(String nomeServico) {
        this.nomeServico = nomeServico;
    }

    public Integer getTempoRespostaMs() {
        return tempoRespostaMs;
    }

    public void setTempoRespostaMs(Integer tempoRespostaMs) {
        this.tempoRespostaMs = tempoRespostaMs;
    }

    public String getDataChamada() {
        return dataChamada;
    }

    public void setDataChamada(String dataChamada) {
        this.dataChamada = dataChamada;
    }
}
