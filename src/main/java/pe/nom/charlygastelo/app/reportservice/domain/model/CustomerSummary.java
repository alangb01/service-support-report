package pe.nom.charlygastelo.app.reportservice.domain.model;

import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class CustomerSummary {
    private List<Account> accounts;
    private List<Card> cards;
    private List<Credit> credits;
    private List<Wallet> wallets;
}
