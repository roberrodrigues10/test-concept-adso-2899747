package com.streaming.StreamingSystem.UserProfiles.DTO.Request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

@Schema(name = "PreferenceRequestDto", description = "DTO para solicitudes de Preference")
public class PreferenceRequestDto {
    
    @NotBlank(message = "El ID del usuario es obligatorio")
    @Size(max = 36, message = "El ID del usuario no puede exceder 36 caracteres")
    @Schema(description = "ID del usuario", example = "user-123")
    private String userId;
    
    @Size(max = 100, message = "La preferencia de tipo de contenido no puede exceder 100 caracteres")
    @Schema(description = "Preferencia de tipo de contenido", example = "MOVIE")
    private String contentTypePreference;
    
    @Size(max = 50, message = "La preferencia de idioma no puede exceder 50 caracteres")
    @Schema(description = "Preferencia de idioma", example = "es")
    private String languagePreference;
    
    @Size(max = 50, message = "La preferencia de calidad no puede exceder 50 caracteres")
    @Schema(description = "Preferencia de calidad", example = "HD")
    private String qualityPreference;
    
    // Getters y Setters
    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }
    
    public String getContentTypePreference() { return contentTypePreference; }
    public void setContentTypePreference(String contentTypePreference) { this.contentTypePreference = contentTypePreference; }
    
    public String getLanguagePreference() { return languagePreference; }
    public void setLanguagePreference(String languagePreference) { this.languagePreference = languagePreference; }
    
    public String getQualityPreference() { return qualityPreference; }
    public void setQualityPreference(String qualityPreference) { this.qualityPreference = qualityPreference; }
}