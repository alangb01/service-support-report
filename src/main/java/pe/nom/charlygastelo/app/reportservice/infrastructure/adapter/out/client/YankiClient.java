package pe.nom.charlygastelo.app.reportservice.infrastructure.adapter.out.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import io.reactivex.rxjava3.core.Single;
import lombok.extern.slf4j.Slf4j;
import pe.nom.charlygastelo.app.reportservice.domain.model.Wallet;
import pe.nom.charlygastelo.app.reportservice.domain.port.YankiRepositoryPort;

@Component
@Slf4j
public class YankiClient implements YankiRepositoryPort {


    private final WebClient webClient;

    public YankiClient(WebClient.Builder builder,
                       @Value("${client.yanki-service.base-url}") String baseUrl) {
        this.webClient = builder.baseUrl(baseUrl).build();
    }

    @Override
    public Single<Wallet> getByPhone(String phoneNumber) {
        return Single.fromPublisher(
                webClient.get()
                        .uri("/customer/{phone}/wallets", phoneNumber)
                        .retrieve()
                        .bodyToMono(Wallet.class)
        );
    }

    @Override
    public Single<Wallet> getByAccount(String id) {
        return Single.fromPublisher(
                webClient.get()
                        .uri("/account/{id}/wallets", id)
                        .retrieve()
                        .bodyToMono(Wallet.class)
        );
    }

    @Override
    public Single<Wallet> getByDni(String documentNumber) {
        return Single.fromPublisher(
                webClient.get()
                        .uri("/customer/{id}/wallets", documentNumber)
                        .retrieve()
                        .bodyToMono(Wallet.class)
        );
    }
}
