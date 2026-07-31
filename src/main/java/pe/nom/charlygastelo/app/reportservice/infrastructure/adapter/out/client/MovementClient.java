package pe.nom.charlygastelo.app.reportservice.infrastructure.adapter.out.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import io.reactivex.rxjava3.core.Flowable;
import lombok.extern.slf4j.Slf4j;
import pe.nom.charlygastelo.app.reportservice.domain.model.Movement;
import pe.nom.charlygastelo.app.reportservice.domain.port.MovementRepositoryPort;

@Component
@Slf4j
public class MovementClient implements MovementRepositoryPort {

    private final WebClient webClient;

    public MovementClient(WebClient.Builder builder,
                          @Value("${client.movement-service.base-url}") String baseUrl) {
        this.webClient = builder.baseUrl(baseUrl).build();
    }

    @Override
    public Flowable<Movement> findLatestMovements(String productId) {
        return Flowable.fromPublisher(
                webClient.get()
                        .uri("/customer/{id}/movements/latest", productId)
                        .retrieve()
                        .bodyToFlux(Movement.class)
        ).doOnError(e -> log.error("[MOVEMENT-CLIENT] Error: {}", e.getMessage()));
    }


    @Override
    public Flowable<Movement> findMovements(String productId) {
        return Flowable.fromPublisher(
                webClient.get()
                        .uri("/customer/{id}/movements", productId)
                        .retrieve()
                        .bodyToFlux(Movement.class)
        ).doOnError(e -> log.error("[MOVEMENT-CLIENT] Error: {}", e.getMessage()));
    }
}
