package pe.nom.charlygastelo.app.reportservice.domain.model;

import lombok.Data;

@Data
public class Card {
    private String id;
    private String customerId;
    private Double creditLimit;
}
