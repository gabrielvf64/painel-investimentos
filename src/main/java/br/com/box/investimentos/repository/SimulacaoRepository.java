package br.com.box.investimentos.repository;


import br.com.box.investimentos.dto.response.SimulacaoPorProdutoDiaResponse;
import br.com.box.investimentos.entity.Simulacao;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

import java.time.LocalDate;
import java.util.List;

@ApplicationScoped
public class SimulacaoRepository implements PanacheRepository<Simulacao> {

    public List<Simulacao> findByClienteId(Long clienteId) {
        return find("cliente.id", clienteId).list();
    }

    public List<SimulacaoPorProdutoDiaResponse> listarPorProdutoDia(LocalDate dataInicio, LocalDate dataFim, String produtoNome) {
        StringBuilder sql = getQuery(dataInicio, dataFim, produtoNome);

        var query = getEntityManager().createNativeQuery(sql.toString());

        if (dataInicio != null) {
            query.setParameter("dataInicio", dataInicio.toString()); // yyyy-MM-dd
        }
        if (dataFim != null) {
            query.setParameter("dataFim", dataFim.toString());
        }
        if (produtoNome != null && !produtoNome.isBlank()) {
            query.setParameter("produtoNome", produtoNome);
        }

        @SuppressWarnings("unchecked")
        List<Object[]> rows = query.getResultList();

        return rows.stream()
                .map(r -> new SimulacaoPorProdutoDiaResponse(
                        (String) r[0],
                        LocalDate.parse((String) r[1]),
                        ((Number) r[2]).longValue(),
                        ((Number) r[3]).doubleValue()
                ))
                .toList();
    }

    private static StringBuilder getQuery(LocalDate dataInicio, LocalDate dataFim, String produtoNome) {
        StringBuilder query = new StringBuilder("""
                SELECT p.nome AS produto,
                       substr(s.data_simulacao, 1, 10) AS dia,
                       COUNT(*) AS quantidade,
                       AVG(s.valor_final) AS media
                FROM simulacoes s
                JOIN produtos p ON s.produto_id = p.id
                WHERE 1=1
                """);

        if (dataInicio != null) {
            query.append(" AND substr(s.data_simulacao, 1, 10) >= :dataInicio");
        }
        if (dataFim != null) {
            query.append(" AND substr(s.data_simulacao, 1, 10) <= :dataFim");
        }
        if (produtoNome != null && !produtoNome.isBlank()) {
            query.append(" AND p.nome = :produtoNome");
        }

        query.append(" GROUP BY p.nome, dia ORDER BY dia DESC, p.nome ASC");
        return query;
    }
}
