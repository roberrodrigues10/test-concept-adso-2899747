package com.streaming.StreamingSystem.ContentManagement.DTO.Request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

@Schema(name = "SerieRequestDto", description = "DTO para solicitudes de Serie")
public class SerieRequestDto {
    
    @NotBlank(message = "El título es obligatorio")
    @Size(max = 200, message = "El título no puede exceder 200 caracteres")
    @Schema(description = "Título de la serie", example = "Breaking Bad")
    private String title;
    
    @Size(max = 1000, message = "La descripción no puede exceder 1000 caracteres")
    @Schema(description = "Descripción de la serie", example = "Un profesor de química se convierte en narcotraficante")
    private String description;
    
    @Min(value = 1, message = "El número total de temporadas debe ser al menos 1")
    @Schema(description = "Número total de temporadas", example = "5")
    private Integer totalSeasons;
    
    @NotBlank(message = "El estado es obligatorio")
    @Size(max = 20, message = "El estado no puede exceder 20 caracteres")
    @Schema(description = "Estado de la serie", example = "COMPLETED")
    private String serieStatus;
    
    @Size(max = 500, message = "La URL del póster no puede exceder 500 caracteres")
    @Schema(description = "URL del póster", example = "https://example.com/poster.jpg")
    private String posterUrl;
    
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