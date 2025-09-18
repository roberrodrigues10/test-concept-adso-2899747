package com.streaming.StreamingSystem.ContentManagement.Entity;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import com.streaming.StreamingSystem.Common.Entity.ABaseEntity;

@Entity
@Table(name = "serie", schema = "contentmanagement")
@Schema(name = "Serie", description = "Entidad que representa una serie")
public class Serie extends ABaseEntity {
    
    @NotBlank(message = "El título es obligatorio")
    @Size(max = 200, message = "El título no puede exceder 200 caracteres")
    @Column(name = "title", nullable = false, length = 200)
    @Schema(description = "Título de la serie", example = "Breaking Bad")
    private String title;
    
    @Size(max = 1000, message = "La descripción no puede exceder 1000 caracteres")
    @Column(name = "description", length = 1000)
    @Schema(description = "Descripción de la serie", example = "Un profesor de química se convierte en narcotraficante")
    private String description;
    
    @Min(value = 1, message = "El número total de temporadas debe ser al menos 1")
    @Column(name = "total_seasons")
    @Schema(description = "Número total de temporadas", example = "5")
    private Integer totalSeasons;
    
    @NotBlank(message = "El estado es obligatorio")
    @Size(max = 20, message = "El estado no puede exceder 20 caracteres")
    @Column(name = "serie_status", nullable = false, length = 20)
    @Schema(description = "Estado de la serie", example = "COMPLETED")
    private String serieStatus;
    
    @Size(max = 500, message = "La URL del póster no puede exceder 500 caracteres")
    @Column(name = "poster_url", length = 500)
    @Schema(description = "URL del póster", example = "https://example.com/poster.jpg")
    private String posterUrl;
    
    // Constructores
    public Serie() {}
    
    public Serie(String title, String description, Integer totalSeasons, String serieStatus) {
        this.title = title;
        this.description = description;
        this.totalSeasons = totalSeasons;
        this.serieStatus = serieStatus;
    }
    
    // Getters y Setters
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public Integer getTotalSeasons() { return totalSeasons; }
    public void setTotalSeasons(Integer totalSeasons) { this.totalSeasons = totalSeasons; }
    
    public String getSerieStatus() { return serieStatus; }
    public void setSerieStatus(String serieStatus) { this.serieStatus = serieStatus; }
    
    public String getPosterUrl() { return posterUrl; }
    public void setPosterUrl(String posterUrl) { this.posterUrl = posterUrl; }
}