package com.streaming.StreamingSystem.UserManagement.Entity;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import com.streaming.StreamingSystem.Common.Entity.ABaseEntity;
import java.math.BigDecimal;

@Entity
@Table(name = "subscription", schema = "usermanagement")
@Schema(name = "Subscription", description = "Entidad que representa un plan de suscripción")
public class Subscription extends ABaseEntity {
    
    @NotBlank(message = "El nombre del plan es obligatorio")
    @Size(max = 100, message = "El nombre del plan no puede exceder 100 caracteres")
    @Column(name = "name", nullable = false, length = 100)
    @Schema(description = "Nombre del plan de suscripción", example = "Premium")
    private String name;
    
    @NotNull(message = "El precio es obligatorio")
    @DecimalMin(value = "0.0", inclusive = false, message = "El precio debe ser mayor a 0")
    @Column(name = "price", nullable = false, precision = 10, scale = 2)
    @Schema(description = "Precio del plan", example = "9.99")
    private BigDecimal price;
    
    @Size(max = 500, message = "Las características no pueden exceder 500 caracteres")
    @Column(name = "features", length = 500)
    @Schema(description = "Características del plan", example = "Acceso ilimitado, HD, Sin anuncios")
    private String features;
    
    @Min(value = 1, message = "El número máximo de dispositivos debe ser al menos 1")
    @Max(value = 10, message = "El número máximo de dispositivos no puede exceder 10")
    @Column(name = "max_devices")
    @Schema(description = "Número máximo de dispositivos permitidos", example = "5")
    private Integer maxDevices;
    
    // Constructores
    public Subscription() {}
    
    public Subscription(String name, BigDecimal price, String features, Integer maxDevices) {
        this.name = name;
        this.price = price;
        this.features = features;
        this.maxDevices = maxDevices;
    }
    
    // Getters y Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }
    
    public String getFeatures() { return features; }
    public void setFeatures(String features) { this.features = features; }
    
    public Integer getMaxDevices() { return maxDevices; }
    public void setMaxDevices(Integer maxDevices) { this.maxDevices = maxDevices; }
}