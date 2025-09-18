package com.streaming.StreamingSystem.Notifications.DTO.Request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.LocalDateTime;

@Schema(name = "NotificationRequestDto", description = "DTO para solicitudes de Notification")
public class NotificationRequestDto {
    
    @NotBlank(message = "El ID del usuario es obligatorio")
    @Size(max = 36, message = "El ID del usuario no puede exceder 36 caracteres")
    @Schema(description = "ID del usuario", example = "user-123")
    private String userId;
    
    @NotBlank(message = "El mensaje es obligatorio")
    @Schema(description = "Mensaje de la notificación", example = "Nuevo contenido disponible")
    private String message;
    
    @NotNull(message = "La fecha de envío es obligatoria")
    @Schema(description = "Fecha de envío", example = "2024-01-15T10:30:00")
    private LocalDateTime sentAt;
    
    @NotBlank(message = "El estado de la notificación es obligatorio")
    @Size(max = 50, message = "El estado no puede exceder 50 caracteres")
    @Schema(description = "Estado de la notificación", example = "SENT")
    private String notificationStatus;
    
    @NotBlank(message = "El tipo de notificación es obligatorio")
    @Size(max = 50, message = "El tipo no puede exceder 50 caracteres")
    @Schema(description = "Tipo de notificación", example = "INFO")
    private String type;
    
    // Getters y Setters
    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }
    
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    
    public LocalDateTime getSentAt() { return sentAt; }
    public void setSentAt(LocalDateTime sentAt) { this.sentAt = sentAt; }
    
    public String getNotificationStatus() { return notificationStatus; }
    public void setNotificationStatus(String notificationStatus) { this.notificationStatus = notificationStatus; }
    
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
}