package pe.nom.charlygastelo.app.reportservice.domain.model;

import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class ReportGenerated {
    private String customerId;
    private LocalDateTime timestamp;
    private CustomerSummary summary;
}
