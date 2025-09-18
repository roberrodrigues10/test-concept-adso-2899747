package com.streaming.StreamingSystem.PlaybackManagement.Entity;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import com.streaming.StreamingSystem.Common.Entity.ABaseEntity;
import java.time.LocalDateTime;

@Entity
@Table(name = "playback", schema = "playbackmanagement")
@Schema(name = "Playback", description = "Entidad que representa el progreso de reproducción")
public class Playback extends ABaseEntity {
    
    @NotBlank(message = "El ID del usuario es obligatorio")
    @Column(name = "user_id", nullable = false)
    @Schema(description = "ID del usuario", example = "uuid-user-id")
    private String userId;
    
    @NotBlank(message = "El ID del contenido es obligatorio")
    @Column(name = "content_id", nullable = false)
    @Schema(description = "ID del contenido", example = "uuid-content-id")
    private String contentId;
    
    @Min(value = 0, message = "El progreso no puede ser negativo")
    @Column(name = "progress")
    @Schema(description = "Progreso de reproducción en segundos", example = "1200")
    private Integer progress = 0;
    
    @Column(name = "last_watched")
    @Schema(description = "Última vez que se reprodujo", example = "2024-01-15T10:30:00")
    private LocalDateTime lastWatched;
    
    @NotNull(message = "El campo completed es obligatorio")
    @Column(name = "completed", nullable = false)
    @Schema(description = "Indica si el contenido fue completado", example = "false")
    private Boolean completed = false;
    
    // Constructores
    public Playback() {}
    
    public Playback(String userId, String contentId) {
        this.userId = userId;
        this.contentId = contentId;
    }
    
    // Getters y Setters
    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }
    
    public String getContentId() { return contentId; }
    public void setContentId(String contentId) { this.contentId = contentId; }
    
    public Integer getProgress() { return progress; }
    public void setProgress(Integer progress) { this.progress = progress; }
    
    public LocalDateTime getLastWatched() { return lastWatched; }
    public void setLastWatched(LocalDateTime lastWatched) { this.lastWatched = lastWatched; }
    
    public Boolean getCompleted() { return completed; }
    public void setCompleted(Boolean completed) { this.completed = completed; }
}