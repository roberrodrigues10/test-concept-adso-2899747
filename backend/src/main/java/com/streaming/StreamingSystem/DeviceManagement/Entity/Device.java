package com.streaming.StreamingSystem.DeviceManagement.Entity;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import com.streaming.StreamingSystem.Common.Entity.ABaseEntity;
import java.time.LocalDateTime;

@Entity
@Table(name = "device", schema = "devicemanagement")
@Schema(name = "Device", description = "Entidad que representa un dispositivo")
public class Device extends ABaseEntity {
    
    @NotBlank(message = "El ID del usuario es obligatorio")
    @Size(max = 36, message = "El ID del usuario no puede exceder 36 caracteres")
    @Column(name = "user_id", nullable = false, length = 36)
    @Schema(description = "ID del usuario", example = "uuid-user-id")
    private String userId;
    
    @NotBlank(message = "El nombre del dispositivo es obligatorio")
    @Size(max = 100, message = "El nombre del dispositivo no puede exceder 100 caracteres")
    @Column(name = "device_name", nullable = false, length = 100)
    @Schema(description = "Nombre del dispositivo", example = "iPhone 13")
    private String deviceName;
    
    @NotBlank(message = "El tipo de dispositivo es obligatorio")
    @Size(max = 50, message = "El tipo de dispositivo no puede exceder 50 caracteres")
    @Column(name = "device_type", nullable = false, length = 50)
    @Schema(description = "Tipo de dispositivo", example = "MOBILE")
    private String deviceType;
    
    @Column(name = "last_used")
    @Schema(description = "Último uso del dispositivo", example = "2024-01-15T10:30:00")
    private LocalDateTime lastUsed;
    
    @NotNull(message = "El campo isActive es obligatorio")
    @Column(name = "is_active", nullable = false)
    @Schema(description = "Indica si el dispositivo está activo", example = "true")
    private Boolean isActive = true;
    
    // Constructores
    public Device() {}
    
    public Device(String userId, String deviceName, String deviceType) {
        this.userId = userId;
        this.deviceName = deviceName;
        this.deviceType = deviceType;
    }
    
    // Getters y Setters
    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }
    
    public String getDeviceName() { return deviceName; }
    public void setDeviceName(String deviceName) { this.deviceName = deviceName; }
    
    public String getDeviceType() { return deviceType; }
    public void setDeviceType(String deviceType) { this.deviceType = deviceType; }
    
    public LocalDateTime getLastUsed() { return lastUsed; }
    public void setLastUsed(LocalDateTime lastUsed) { this.lastUsed = lastUsed; }
    
    public Boolean getIsActive() { return isActive; }
    public void setIsActive(Boolean isActive) { this.isActive = isActive; }
}