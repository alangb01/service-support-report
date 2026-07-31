package pe.nom.charlygastelo.app.reportservice.domain.port;

import io.reactivex.rxjava3.core.Flowable;
import pe.nom.charlygastelo.app.reportservice.domain.model.Movement;

public interface MovementRepositoryPort {
    Flowable<Movement> findMovements(String productId);
    Flowable<Movement> findLatestMovements(String productId);
}
