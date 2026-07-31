package pe.nom.charlygastelo.app.reportservice.domain.port;

import io.reactivex.rxjava3.core.Single;
import pe.nom.charlygastelo.app.reportservice.domain.model.Wallet;


public interface YankiRepositoryPort {
    Single<Wallet> getByDni(String dni);
    Single<Wallet> getByPhone(String phoneNumber);
    Single<Wallet> getByAccount(String id);
}
