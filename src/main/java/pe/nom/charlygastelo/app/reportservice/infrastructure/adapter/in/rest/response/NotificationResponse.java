package pe.nom.charlygastelo.app.reportservice.infrastructure.adapter.in.rest.response;

import java.time.LocalDateTime;

public record NotificationResponse(
        String id,
        String customerId,
        String recipient,
        String type,
        String channel,
        String status,
        String title,
        String message,
        String sourceEventId,
        String sourceService,
        LocalDateTime createdAt,
        LocalDateTime sentAt,
        LocalDateTime readAt
) {
}