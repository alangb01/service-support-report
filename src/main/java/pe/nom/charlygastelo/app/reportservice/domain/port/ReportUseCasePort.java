package pe.nom.charlygastelo.app.reportservice.domain.port;

import io.reactivex.rxjava3.core.Flowable;
import io.reactivex.rxjava3.core.Single;
import pe.nom.charlygastelo.app.reportservice.domain.model.CustomerSummary;
import pe.nom.charlygastelo.app.reportservice.domain.model.Movement;

public interface ReportUseCasePort {
    Flowable<Movement> latestMovements(String productType, String productId);
    Single<CustomerSummary> customerSummary(String customerId);
}
