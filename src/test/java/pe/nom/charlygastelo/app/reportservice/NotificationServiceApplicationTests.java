package pe.nom.charlygastelo.app.reportservice;

import static org.mockito.ArgumentMatchers.eq;

import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import org.mockito.Mockito;
import org.springframework.boot.SpringApplication;
import org.springframework.context.ConfigurableApplicationContext;

class NotificationServiceApplicationTests {

    @Test
    void mainShouldRunSpringApplication() {
        String[] args = new String[]{};

        try (MockedStatic<SpringApplication> springApplication = Mockito.mockStatic(SpringApplication.class)) {
            springApplication.when(() -> SpringApplication.run(
                            eq(ReportServiceApplication.class),
                            eq(args)
                    ))
                    .thenReturn(Mockito.mock(ConfigurableApplicationContext.class));

            ReportServiceApplication.main(args);

            springApplication.verify(() -> SpringApplication.run(
                    ReportServiceApplication.class,
                    args
            ));
        }
    }
}