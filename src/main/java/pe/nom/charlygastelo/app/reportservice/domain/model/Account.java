package pe.nom.charlygastelo.app.reportservice.domain.model;

import lombok.Data;

@Data
public class Account {
    private String id;
    private String customerId;
    private Double balance;
}
