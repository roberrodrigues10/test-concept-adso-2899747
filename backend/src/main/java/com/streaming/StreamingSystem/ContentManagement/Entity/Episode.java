package com.streaming.StreamingSystem.ContentManagement.Entity;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import com.streaming.StreamingSystem.Common.Entity.ABaseEntity;

@Entity
@Table(name = "episode", schema = "contentmanagement")
@Schema(name = "episode", description = "Entidad que representa episode")
public class Episode extends ABaseEntity {

    @NotBlank(message = "El campo es obligatorio")
    @Size(max = 200, message = "El campo no puede exceder 200 caracteres")
    @Schema(description = "Título del episodio", example = "ejemplo")
    @Column(name = "title", nullable = false, length = 200)
    private String title;

    @NotBlank(message = "El campo es obligatorio")
    @Size(max = 36, message = "El campo no puede exceder 36 caracteres")
    @Schema(description = "ID de la temporada", example = "ejemplo")
    @Column(name = "seasonid", nullable = false, length = 36)
    private String seasonId;

    @NotNull(message = "El campo es obligatorio")
    @Schema(description = "Número de episodio", example = "ejemplo")
    @Column(name = "episodenumber", nullable = false)
    private Integer episodeNumber;

    @Schema(description = "Duración en minutos", example = "ejemplo")
    @Column(name = "duration", nullable = true)
    private Integer duration;

    @Schema(description = "Descripción", example = "ejemplo")
    @Column(name = "description", nullable = true, columnDefinition = "TEXT")
    private String description;

    @Size(max = 500, message = "El campo no puede exceder 500 caracteres")
    @Schema(description = "URL del video", example = "ejemplo")
    @Column(name = "videourl", nullable = true, length = 500)
    private String videoUrl;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getSeasonId() {
        return seasonId;
    }

    public void setSeasonId(String seasonId) {
        this.seasonId = seasonId;
    }

    public Integer getEpisodeNumber() {
        return episodeNumber;
    }

    public void setEpisodeNumber(Integer episodeNumber) {
        this.episodeNumber = episodeNumber;
    }

    public Integer getDuration() {
        return duration;
    }

    public void setDuration(Integer duration) {
        this.duration = duration;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getVideoUrl() {
        return videoUrl;
    }

    public void setVideoUrl(String videoUrl) {
        this.videoUrl = videoUrl;
    }

}