package pe.nom.charlygastelo.app.reportservice.infrastructure.adapter.in.rest.handler;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import pe.nom.charlygastelo.app.reportservice.infrastructure.adapter.in.rest.response.ErrorResponse;


@RestControllerAdvice
public class GlobalExceptionHandler {


    // 500 - Errores técnicos
    @ExceptionHandler({
            RuntimeException.class
    })
    public ResponseEntity<ErrorResponse> handleInfrastructureErrors(RuntimeException ex) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ErrorResponse("INTERNAL_ERROR", ex.getMessage()));
    }
}

