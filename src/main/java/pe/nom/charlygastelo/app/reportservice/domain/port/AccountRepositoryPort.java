package pe.nom.charlygastelo.app.reportservice.domain.port;

import io.reactivex.rxjava3.core.Flowable;
import pe.nom.charlygastelo.app.reportservice.domain.model.Account;


public interface AccountRepositoryPort {
    Flowable<Account> findAccounts(String customerId);
}
