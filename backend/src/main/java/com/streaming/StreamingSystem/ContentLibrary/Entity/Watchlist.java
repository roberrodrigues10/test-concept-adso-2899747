package com.streaming.StreamingSystem.ContentLibrary.Entity;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import com.streaming.StreamingSystem.Common.Entity.ABaseEntity;

@Entity
@Table(name = "watchlist", schema = "contentlibrary")
@Schema(name = "Watchlist", description = "Entidad que representa una lista de reproducción")
public class Watchlist extends ABaseEntity {
    
    @NotBlank(message = "El ID del usuario es obligatorio")
    @Size(max = 36, message = "El ID del usuario no puede exceder 36 caracteres")
    @Column(name = "user_id", nullable = false, length = 36)
    @Schema(description = "ID del usuario", example = "uuid-user-id")
    private String userId;
    
    @NotBlank(message = "El ID del contenido es obligatorio")
    @Size(max = 36, message = "El ID del contenido no puede exceder 36 caracteres")
    @Column(name = "content_id", nullable = false, length = 36)
    @Schema(description = "ID del contenido", example = "uuid-content-id")
    private String contentId;
    
    @Size(max = 50, message = "El tipo de lista no puede exceder 50 caracteres")
    @Column(name = "list_type", length = 50)
    @Schema(description = "Tipo de lista", example = "FAVORITES")
    private String listType;
    
    // Constructores
    public Watchlist() {}
    
    public Watchlist(String userId, String contentId, String listType) {
        this.userId = userId;
        this.contentId = contentId;
        this.listType = listType;
    }
    
    // Getters y Setters
    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }
    
    public String getContentId() { return contentId; }
    public void setContentId(String contentId) { this.contentId = contentId; }
    
    public String getListType() { return listType; }
    public void setListType(String listType) { this.listType = listType; }
}