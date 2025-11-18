package br.com.box.investimentos.filter;

import br.com.box.investimentos.service.TelemetriaService;
import jakarta.ws.rs.container.ContainerRequestContext;
import jakarta.ws.rs.container.ContainerResponseContext;
import jakarta.ws.rs.container.ContainerResponseFilter;
import jakarta.ws.rs.ext.Provider;

@Provider
public class TelemetriaResponseFilter implements ContainerResponseFilter {

    private final TelemetriaService telemetriaService;

    public TelemetriaResponseFilter(TelemetriaService telemetriaService) {
        this.telemetriaService = telemetriaService;
    }

    @Override
    public void filter(ContainerRequestContext requestContext, ContainerResponseContext responseContext) {
        Long inicio = (Long) requestContext.getProperty("inicioTempo");

        if (inicio != null) {
            long fim = System.currentTimeMillis();
            int tempoResposta = (int) (fim - inicio);

            String path = requestContext.getUriInfo().getPath();

            telemetriaService.registrarChamada(formataPath(path), tempoResposta);
        }
    }

    private String formataPath(String path) {
        String semQueryParams = path.split("\\?")[0];

        String semIdsNumericos = semQueryParams.replaceAll("/\\d+", "");

        return semIdsNumericos.replaceAll(
                "/[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}",
                ""
        );
    }
}
