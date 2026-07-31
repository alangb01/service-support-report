package pe.nom.charlygastelo.app.reportservice.infrastructure.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import pe.nom.charlygastelo.app.reportservice.application.usecase.ReportUseCase;
import pe.nom.charlygastelo.app.reportservice.domain.port.*;


@Configuration
public class BeanConfig {

    @Bean
    public ReportUseCase reportUseCase(
            MovementRepositoryPort movementRepository,
            AccountRepositoryPort accountRepository,
            CardRepositoryPort cardRepository,
            CreditRepositoryPort creditRepository,
            YankiRepositoryPort yankiRepository
    ) {
        return new ReportUseCase(
                accountRepository,
                cardRepository,
                creditRepository,
                movementRepository,
                yankiRepository
        );
    }
}
