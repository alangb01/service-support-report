package pe.nom.charlygastelo.app.reportservice.infrastructure.adapter.out.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import io.reactivex.rxjava3.core.Flowable;
import lombok.extern.slf4j.Slf4j;
import pe.nom.charlygastelo.app.reportservice.domain.model.*;
import pe.nom.charlygastelo.app.reportservice.domain.port.AccountRepositoryPort;

@Component
@Slf4j
public class AccountClient implements AccountRepositoryPort {


    private final WebClient webClient;

    public AccountClient(WebClient.Builder builder,
                         @Value("${client.account-service.base-url}") String baseUrl) {
        this.webClient = builder.baseUrl(baseUrl).build();
    }

    @Override
    public Flowable<Account> findAccounts(String customerId) {
        return Flowable.fromPublisher(
                webClient.get()
                        .uri("/accounts/{id}/accounts", customerId)
                        .retrieve()
                        .bodyToFlux(Account.class)
        );
    }
}
