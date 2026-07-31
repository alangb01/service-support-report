package pe.nom.charlygastelo.app.reportservice.domain.port;

import io.reactivex.rxjava3.core.Flowable;
import pe.nom.charlygastelo.app.reportservice.domain.model.Credit;


public interface CreditRepositoryPort {
    Flowable<Credit> findCredits(String customerId);
}
