package com.streaming.StreamingSystem.ContentManagement.DTO.Request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

@Schema(name = "SeasonRequestDto", description = "DTO para solicitudes de Season")
public class SeasonRequestDto {
    
    @NotNull(message = "El número de temporada es obligatorio")
    @Min(value = 1, message = "El número de temporada debe ser al menos 1")
    @Schema(description = "Número de temporada", example = "1")
    private Integer seasonNumber;
    
    @NotBlank(message = "El ID de la serie es obligatorio")
    @Size(max = 36, message = "El ID de la serie no puede exceder 36 caracteres")
    @Schema(description = "ID de la serie", example = "serie-123")
    private String serieId;
    
    @NotBlank(message = "El título es obligatorio")
    @Size(max = 200, message = "El título no puede exceder 200 caracteres")
    @Schema(description = "Título de la temporada", example = "Temporada 1")
    private String title;
    
    @Size(max = 1000, message = "La descripción no puede exceder 1000 caracteres")
    @Schema(description = "Descripción de la temporada", example = "La primera temporada de la serie")
    private String description;
    
    // Getters y Setters
    public Integer getSeasonNumber() { return seasonNumber; }
    public void setSeasonNumber(Integer seasonNumber) { this.seasonNumber = seasonNumber; }
    
    public String getSerieId() { return serieId; }
    public void setSerieId(String serieId) { this.serieId = serieId; }
    
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}