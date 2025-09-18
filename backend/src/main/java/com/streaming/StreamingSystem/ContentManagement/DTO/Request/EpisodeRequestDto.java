package com.streaming.StreamingSystem.ContentManagement.DTO.Request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

@Schema(name = "EpisodeRequestDto", description = "DTO para solicitudes de Episode")
public class EpisodeRequestDto {
    
    @NotBlank(message = "El título es obligatorio")
    @Size(max = 200, message = "El título no puede exceder 200 caracteres")
    @Schema(description = "Título del episodio", example = "Pilot")
    private String title;
    
    @NotBlank(message = "El ID de la temporada es obligatorio")
    @Size(max = 36, message = "El ID de la temporada no puede exceder 36 caracteres")
    @Schema(description = "ID de la temporada", example = "season-123")
    private String seasonId;
    
    @NotNull(message = "El número de episodio es obligatorio")
    @Min(value = 1, message = "El número de episodio debe ser al menos 1")
    @Schema(description = "Número de episodio", example = "1")
    private Integer episodeNumber;
    
    @Min(value = 1, message = "La duración debe ser al menos 1 minuto")
    @Schema(description = "Duración en minutos", example = "45")
    private Integer duration;
    
    @Size(max = 1000, message = "La descripción no puede exceder 1000 caracteres")
    @Schema(description = "Descripción del episodio", example = "El primer episodio de la serie")
    private String description;
    
    @Size(max = 500, message = "La URL del video no puede exceder 500 caracteres")
    @Schema(description = "URL del video", example = "https://example.com/video.mp4")
    private String videoUrl;
    
    // Getters y Setters
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    
    public String getSeasonId() { return seasonId; }
    public void setSeasonId(String seasonId) { this.seasonId = seasonId; }
    
    public Integer getEpisodeNumber() { return episodeNumber; }
    public void setEpisodeNumber(Integer episodeNumber) { this.episodeNumber = episodeNumber; }
    
    public Integer getDuration() { return duration; }
    public void setDuration(Integer duration) { this.duration = duration; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public String getVideoUrl() { return videoUrl; }
    public void setVideoUrl(String videoUrl) { this.videoUrl = videoUrl; }
}