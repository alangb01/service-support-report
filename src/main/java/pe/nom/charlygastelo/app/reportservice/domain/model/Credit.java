package pe.nom.charlygastelo.app.reportservice.domain.model;

import lombok.Data;

@Data
public class Credit {
    private String id;
    private String customerId;
    private Double debt;
}
