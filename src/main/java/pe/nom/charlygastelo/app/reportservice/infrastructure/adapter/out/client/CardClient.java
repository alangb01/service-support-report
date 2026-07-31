package pe.nom.charlygastelo.app.reportservice.infrastructure.adapter.out.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import io.reactivex.rxjava3.core.Flowable;
import lombok.extern.slf4j.Slf4j;
import pe.nom.charlygastelo.app.reportservice.domain.model.Card;
import pe.nom.charlygastelo.app.reportservice.domain.port.CardRepositoryPort;

@Component
@Slf4j
public class CardClient implements CardRepositoryPort {

    private final WebClient webClient;

    public CardClient(WebClient.Builder builder,
                      @Value("${client.card-service.base-url}") String baseUrl) {
        this.webClient = builder.baseUrl(baseUrl).build();
    }

    @Override
    public Flowable<Card> findCards(String customerId) {
        return Flowable.fromPublisher(
                webClient.get()
                        .uri("/customer/{id}/cards", customerId)
                        .retrieve()
                        .bodyToFlux(Card.class)
        );
    }
}
