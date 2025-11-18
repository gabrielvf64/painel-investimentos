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
            telemetriaService.registrarChamada(path, tempoResposta);
        }
    }
}
