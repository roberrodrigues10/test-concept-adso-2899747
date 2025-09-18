package com.streaming.StreamingSystem.UserProfiles.Entity;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import com.streaming.StreamingSystem.Common.Entity.ABaseEntity;

@Entity
@Table(name = "preference", schema = "userprofiles")
@Schema(name = "preference", description = "Entidad que representa preference")
public class Preference extends ABaseEntity {

    @NotBlank(message = "El campo es obligatorio")
    @Size(max = 36, message = "El campo no puede exceder 36 caracteres")
    @Schema(description = "ID del usuario", example = "ejemplo")
    @Column(name = "userid", nullable = false, length = 36)
    private String userId;

    @Size(max = 100, message = "El campo no puede exceder 100 caracteres")
    @Schema(description = "Preferencia de tipo de contenido", example = "ejemplo")
    @Column(name = "contenttypepreference", nullable = true, length = 100)
    private String contentTypePreference;

    @Size(max = 50, message = "El campo no puede exceder 50 caracteres")
    @Schema(description = "Preferencia de idioma", example = "ejemplo")
    @Column(name = "languagepreference", nullable = true, length = 50)
    private String languagePreference;

    @Size(max = 50, message = "El campo no puede exceder 50 caracteres")
    @Schema(description = "Preferencia de calidad", example = "ejemplo")
    @Column(name = "qualitypreference", nullable = true, length = 50)
    private String qualityPreference;

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getContentTypePreference() {
        return contentTypePreference;
    }

    public void setContentTypePreference(String contentTypePreference) {
        this.contentTypePreference = contentTypePreference;
    }

    public String getLanguagePreference() {
        return languagePreference;
    }

    public void setLanguagePreference(String languagePreference) {
        this.languagePreference = languagePreference;
    }

    public String getQualityPreference() {
        return qualityPreference;
    }

    public void setQualityPreference(String qualityPreference) {
        this.qualityPreference = qualityPreference;
    }

}