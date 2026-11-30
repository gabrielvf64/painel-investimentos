package br.com.box.investimentos.repository;

import br.com.box.investimentos.entity.Telemetria;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;

@ApplicationScoped
public class TelemetriaRepository implements PanacheRepository<Telemetria> {

    public List<Object[]> obterAgregadoPorPeriodo(String inicio, String fim) {
        return getEntityManager()
                .createQuery("""
                            SELECT t.nomeServico, COUNT(t.id), AVG(t.tempoRespostaMs)
                            FROM Telemetria t
                            WHERE t.dataChamada BETWEEN :inicio AND :fim
                            GROUP BY t.nomeServico
                        """, Object[].class)
                .setParameter("inicio", inicio)
                .setParameter("fim", fim)
                .getResultList();
    }
}
