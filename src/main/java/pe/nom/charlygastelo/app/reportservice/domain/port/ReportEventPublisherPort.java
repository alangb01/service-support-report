package pe.nom.charlygastelo.app.reportservice.domain.port;

import io.reactivex.rxjava3.core.Completable;
import pe.nom.charlygastelo.app.reportservice.domain.model.ReportGenerated;

public interface ReportEventPublisherPort {
    Completable publish(ReportGenerated event);
}
