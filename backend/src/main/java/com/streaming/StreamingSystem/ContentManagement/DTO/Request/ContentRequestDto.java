package com.streaming.StreamingSystem.ContentManagement.DTO.Request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.LocalDate;
import java.math.BigDecimal;

@Schema(name = "ContentRequestDto", description = "DTO para solicitudes de Content")
public class ContentRequestDto {
    
    @NotBlank(message = "El título es obligatorio")
    @Size(max = 200, message = "El título no puede exceder 200 caracteres")
    @Schema(description = "Título del contenido", example = "Avengers: Endgame")
    private String title;
    
    @Size(max = 1000, message = "La descripción no puede exceder 1000 caracteres")
    @Schema(description = "Descripción del contenido", example = "Los Vengadores se unen para luchar contra Thanos")
    private String description;
    
    @Min(value = 1, message = "La duración debe ser al menos 1 minuto")
    @Schema(description = "Duración en minutos", example = "181")
    private Integer duration;
    
    @Past(message = "La fecha de lanzamiento debe ser en el pasado")
    @Schema(description = "Fecha de lanzamiento", example = "2019-04-26")
    private LocalDate releaseDate;
    
    @NotBlank(message = "El tipo de contenido es obligatorio")
    @Size(max = 50, message = "El tipo de contenido no puede exceder 50 caracteres")
    @Schema(description = "Tipo de contenido", example = "MOVIE")
    private String contentType;
    
    @DecimalMin(value = "1.0", message = "La calificación debe ser al menos 1.0")
    @DecimalMax(value = "5.0", message = "La calificación no puede exceder 5.0")
    @Schema(description = "Calificación del contenido", example = "4.5")
    private BigDecimal rating;
    
    @Size(max = 500, message = "La URL del póster no puede exceder 500 caracteres")
    @Schema(description = "URL del póster", example = "https://example.com/poster.jpg")
    private String posterUrl;
    
    @Size(max = 500, message = "La URL del tráiler no puede exceder 500 caracteres")
    @Schema(description = "URL del tráiler", example = "https://example.com/trailer.mp4")
    private String trailerUrl;
    
    // Getters y Setters
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public Integer getDuration() { return duration; }
    public void setDuration(Integer duration) { this.duration = duration; }
    
    public LocalDate getReleaseDate() { return releaseDate; }
    public void setReleaseDate(LocalDate releaseDate) { this.releaseDate = releaseDate; }
    
    public String getContentType() { return contentType; }
    public void setContentType(String contentType) { this.contentType = contentType; }
    
    public BigDecimal getRating() { return rating; }
    public void setRating(BigDecimal rating) { this.rating = rating; }
    
    public String getPosterUrl() { return posterUrl; }
    public void setPosterUrl(String posterUrl) { this.posterUrl = posterUrl; }
    
    public String getTrailerUrl() { return trailerUrl; }
    public void setTrailerUrl(String trailerUrl) { this.trailerUrl = trailerUrl; }
}