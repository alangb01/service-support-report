package pe.nom.charlygastelo.app.reportservice.domain.port;

import io.reactivex.rxjava3.core.Flowable;
import pe.nom.charlygastelo.app.reportservice.domain.model.Card;


public interface CardRepositoryPort {
    Flowable<Card> findCards(String customerId);
}
