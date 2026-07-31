package pe.nom.charlygastelo.app.reportservice.domain.model;

import java.time.LocalDateTime;
import lombok.Data;

@Data
public class Movement {
    private String id;
    private String productId;
    private String type;
    private Double amount;
    private LocalDateTime date;
}
