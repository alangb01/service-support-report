package pe.nom.charlygastelo.app.reportservice.application.usecase;

import java.util.List;
import org.springframework.stereotype.Service;
import io.reactivex.rxjava3.core.Flowable;
import io.reactivex.rxjava3.core.Single;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import pe.nom.charlygastelo.app.reportservice.domain.model.*;
import pe.nom.charlygastelo.app.reportservice.domain.port.*;


@Service
@RequiredArgsConstructor
@Slf4j
public class ReportUseCase implements ReportUseCasePort {

    private final AccountRepositoryPort accountRepository;
    private final CardRepositoryPort cardRepository;
    private final CreditRepositoryPort creditRepository;
    private final MovementRepositoryPort movementRepository;
    private final YankiRepositoryPort walletRepository;

    @Override
    public Flowable<Movement> latestMovements(String productType, String productId) {
        log.info("[REPORT-USECASE] Últimos movimientos para {} {}", productType, productId);

        return movementRepository.findLatestMovements(productId)
                .doOnNext(m -> log.debug("[REPORT-USECASE] Movimiento {}", m))
                .doOnError(e -> log.error("[REPORT-USECASE] Error: {}", e.getMessage()));
    }

    @Override
    public Single<CustomerSummary> customerSummary(String customerId) {
        log.info("[REPORT-USECASE] Generando resumen para cliente {}", customerId);

        Single<List<Account>> accounts = accountRepository.findAccounts(customerId).toList();
        Single<List<Card>> cards = cardRepository.findCards(customerId).toList();
        Single<List<Credit>> credits = creditRepository.findCredits(customerId).toList();
        Single<List<Wallet>> wallets = Single.just(List.of());

        return Single.zip(accounts, cards, credits, wallets,
                        CustomerSummary::new
        )
        .doOnSuccess(r -> log.info("[REPORT-USECASE] Resumen generado para {}", customerId))
        .doOnError(e -> log.error("[REPORT-USECASE] Error: {}", e.getMessage()));
    }
}
