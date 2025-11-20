package br.com.box.investimentos.entity;

import br.com.box.investimentos.enums.RiscoProduto;
import br.com.box.investimentos.enums.TipoProduto;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.util.List;

@Entity
@Table(name = "produtos")
public class Produto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    private String nome;

    @Enumerated(EnumType.STRING)
    private TipoProduto tipo;

    private BigDecimal rentabilidade;

    @Enumerated(EnumType.STRING)
    private RiscoProduto risco;

    @OneToMany(mappedBy = "produto", cascade = CascadeType.ALL)
    private List<Simulacao> simulacoes;

    public Produto() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public TipoProduto getTipo() {
        return tipo;
    }

    public void setTipo(TipoProduto tipo) {
        this.tipo = tipo;
    }

    public BigDecimal getRentabilidade() {
        return rentabilidade;
    }

    public void setRentabilidade(BigDecimal rentabilidade) {
        this.rentabilidade = rentabilidade;
    }

    public RiscoProduto getRisco() {
        return risco;
    }

    public void setRisco(RiscoProduto risco) {
        this.risco = risco;
    }
}
