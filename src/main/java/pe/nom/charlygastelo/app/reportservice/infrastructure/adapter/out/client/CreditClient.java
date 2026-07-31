package pe.nom.charlygastelo.app.reportservice.infrastructure.adapter.out.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import io.reactivex.rxjava3.core.Flowable;
import lombok.extern.slf4j.Slf4j;
import pe.nom.charlygastelo.app.reportservice.domain.model.Credit;
import pe.nom.charlygastelo.app.reportservice.domain.port.CreditRepositoryPort;

@Component
@Slf4j
public class CreditClient implements CreditRepositoryPort {

    private final WebClient webClient;

    public CreditClient(WebClient.Builder builder,
                        @Value("${client.credit-service.base-url}") String baseUrl) {
        this.webClient = builder.baseUrl(baseUrl).build();
    }

    @Override
    public Flowable<Credit> findCredits(String customerId) {
        return Flowable.fromPublisher(
                webClient.get()
                        .uri("/customer/{id}/credits", customerId)
                        .retrieve()
                        .bodyToFlux(Credit.class)
        );
    }
}
