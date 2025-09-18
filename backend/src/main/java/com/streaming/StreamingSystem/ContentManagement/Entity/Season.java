package com.streaming.StreamingSystem.ContentManagement.Entity;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import com.streaming.StreamingSystem.Common.Entity.ABaseEntity;

@Entity
@Table(name = "season", schema = "contentmanagement")
@Schema(name = "season", description = "Entidad que representa season")
public class Season extends ABaseEntity {

    @NotNull(message = "El campo es obligatorio")
    @Schema(description = "Número de temporada", example = "ejemplo")
    @Column(name = "seasonnumber", nullable = false)
    private Integer seasonNumber;

    @NotBlank(message = "El campo es obligatorio")
    @Size(max = 36, message = "El campo no puede exceder 36 caracteres")
    @Schema(description = "ID de la serie", example = "ejemplo")
    @Column(name = "serieid", nullable = false, length = 36)
    private String serieId;

    @NotBlank(message = "El campo es obligatorio")
    @Size(max = 200, message = "El campo no puede exceder 200 caracteres")
    @Schema(description = "Título de la temporada", example = "ejemplo")
    @Column(name = "title", nullable = false, length = 200)
    private String title;

    @Schema(description = "Descripción", example = "ejemplo")
    @Column(name = "description", nullable = true, columnDefinition = "TEXT")
    private String description;

    public Integer getSeasonNumber() {
        return seasonNumber;
    }

    public void setSeasonNumber(Integer seasonNumber) {
        this.seasonNumber = seasonNumber;
    }

    public String getSerieId() {
        return serieId;
    }

    public void setSerieId(String serieId) {
        this.serieId = serieId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

}