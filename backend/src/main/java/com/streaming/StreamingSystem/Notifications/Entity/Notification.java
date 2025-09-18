package com.streaming.StreamingSystem.Notifications.Entity;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import com.streaming.StreamingSystem.Common.Entity.ABaseEntity;
import java.time.LocalDateTime;

@Entity
@Table(name = "notification", schema = "notifications")
@Schema(name = "notification", description = "Entidad que representa notification")
public class Notification extends ABaseEntity {

    @NotBlank(message = "El campo es obligatorio")
    @Size(max = 36, message = "El campo no puede exceder 36 caracteres")
    @Schema(description = "ID del usuario", example = "ejemplo")
    @Column(name = "userid", nullable = false, length = 36)
    private String userId;

    @NotBlank(message = "El campo es obligatorio")
    @Schema(description = "Mensaje", example = "ejemplo")
    @Column(name = "message", nullable = false, columnDefinition = "TEXT")
    private String message;

    @NotNull(message = "El campo es obligatorio")
    @Schema(description = "Fecha de envío", example = "ejemplo")
    @Column(name = "sentat", nullable = false)
    private LocalDateTime sentAt;

    @NotBlank(message = "El campo es obligatorio")
    @Size(max = 50, message = "El campo no puede exceder 50 caracteres")
    @Schema(description = "Estado de la notificación", example = "SENT")
    @Column(name = "notification_status", nullable = false, length = 50)
    private String notificationStatus;

    @NotBlank(message = "El campo es obligatorio")
    @Size(max = 50, message = "El campo no puede exceder 50 caracteres")
    @Schema(description = "Tipo de notificación", example = "ejemplo")
    @Column(name = "type", nullable = false, length = 50)
    private String type;

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public LocalDateTime getSentAt() {
        return sentAt;
    }

    public void setSentAt(LocalDateTime sentAt) {
        this.sentAt = sentAt;
    }

    public String getNotificationStatus() {
        return notificationStatus;
    }

    public void setNotificationStatus(String notificationStatus) {
        this.notificationStatus = notificationStatus;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

}