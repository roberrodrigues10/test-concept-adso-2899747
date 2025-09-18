package com.streaming.StreamingSystem.UserManagement.Entity;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import com.streaming.StreamingSystem.Common.Entity.ABaseEntity;

@Entity
@Table(name = "profile", schema = "usermanagement")
@Schema(name = "Profile", description = "Entidad que representa un perfil de usuario")
public class Profile extends ABaseEntity {
    
    @NotBlank(message = "El nombre del perfil es obligatorio")
    @Size(max = 50, message = "El nombre del perfil no puede exceder 50 caracteres")
    @Column(name = "profile_name", nullable = false, length = 50)
    @Schema(description = "Nombre del perfil", example = "Mi Perfil")
    private String profileName;
    
    @Size(max = 500, message = "La URL del avatar no puede exceder 500 caracteres")
    @Column(name = "avatar_url", length = 500)
    @Schema(description = "URL del avatar del perfil", example = "https://example.com/avatar.jpg")
    private String avatarUrl;
    
    @NotNull(message = "El campo is_kids_profile es obligatorio")
    @Column(name = "is_kids_profile", nullable = false)
    @Schema(description = "Indica si es un perfil para niños", example = "false")
    private Boolean isKidsProfile = false;
    
    // Constructores
    public Profile() {}
    
    public Profile(String profileName, String avatarUrl, Boolean isKidsProfile) {
        this.profileName = profileName;
        this.avatarUrl = avatarUrl;
        this.isKidsProfile = isKidsProfile;
    }
    
    // Getters y Setters
    public String getProfileName() { return profileName; }
    public void setProfileName(String profileName) { this.profileName = profileName; }
    
    public String getAvatarUrl() { return avatarUrl; }
    public void setAvatarUrl(String avatarUrl) { this.avatarUrl = avatarUrl; }
    
    public Boolean getIsKidsProfile() { return isKidsProfile; }
    public void setIsKidsProfile(Boolean isKidsProfile) { this.isKidsProfile = isKidsProfile; }
}