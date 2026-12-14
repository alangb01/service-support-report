package pe.nom.charlygastelo.app.reportservice.infrastructure.adapter.in.rest;

import org.springframework.web.bind.annotation.*;
import io.reactivex.rxjava3.core.Flowable;
import io.reactivex.rxjava3.core.Single;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import pe.nom.charlygastelo.app.reportservice.domain.model.*;
import pe.nom.charlygastelo.app.reportservice.domain.port.ReportUseCasePort;

@RestController
@RequestMapping("/api/reports")
@SecurityRequirement(name = "bearerAuth")
@RequiredArgsConstructor
@Slf4j
public class ReportController {

    private final ReportUseCasePort reportUseCase;


    @GetMapping("/customers/{customerId}/products")
    public Flowable<Movement> products(@PathVariable String customerId) {
        log.info("[REPORT-CONTROLLER] Últimos movimientos de cuenta {}", customerId);
        return reportUseCase.latestMovements("ACCOUNT", customerId);
    }


    @GetMapping("/customers/{customerId}/movements")
    public Single<CustomerSummary> movements(@PathVariable String customerId) {
        log.info("[REPORT-CONTROLLER] Resumen para cliente {}", customerId);
        return reportUseCase.customerSummary(customerId);
    }

    /**
     * Últimos movimientos de una cuenta.
     * Path variable: id (identificador de la cuenta)
     * Respuesta: 200 -> JSON array de Movement
     */
    @GetMapping("/accounts/{id}/movements/latest")

    public Flowable<Movement> latestAccountMovements(@PathVariable String id) {
        log.info("[REPORT-CONTROLLER] Últimos movimientos de cuenta {}", id);
        return reportUseCase.latestMovements("ACCOUNT", id);
    }

    /**
     * Resumen de cliente.
     * Path variable: id (identificador del cliente)
     * Respuesta: 200 -> CustomerSummary
     */
    @GetMapping("/customers/{id}/summary")

    public Single<CustomerSummary> customerSummary(@PathVariable String id) {
        log.info("[REPORT-CONTROLLER] Resumen para cliente {}", id);
        return reportUseCase.customerSummary(id);
    }
}
