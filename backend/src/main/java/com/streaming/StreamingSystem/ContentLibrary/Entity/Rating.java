package com.streaming.StreamingSystem.ContentLibrary.Entity;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import com.streaming.StreamingSystem.Common.Entity.ABaseEntity;

@Entity
@Table(name = "rating", schema = "contentlibrary")
@Schema(name = "Rating", description = "Entidad que representa una calificación")
public class Rating extends ABaseEntity {
    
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
    
    @NotNull(message = "El valor de calificación es obligatorio")
    @Min(value = 1, message = "La calificación mínima es 1")
    @Max(value = 5, message = "La calificación máxima es 5")
    @Column(name = "rating_value", nullable = false)
    @Schema(description = "Valor de calificación", example = "4")
    private Integer ratingValue;
    
    @Size(max = 500, message = "El comentario no puede exceder 500 caracteres")
    @Column(name = "comment", length = 500)
    @Schema(description = "Comentario de la calificación", example = "Excelente película")
    private String comment;
    
    // Constructores
    public Rating() {}
    
    public Rating(String userId, String contentId, Integer ratingValue) {
        this.userId = userId;
        this.contentId = contentId;
        this.ratingValue = ratingValue;
    }
    
    // Getters y Setters
    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }
    
    public String getContentId() { return contentId; }
    public void setContentId(String contentId) { this.contentId = contentId; }
    
    public Integer getRatingValue() { return ratingValue; }
    public void setRatingValue(Integer ratingValue) { this.ratingValue = ratingValue; }
    
    public String getComment() { return comment; }
    public void setComment(String comment) { this.comment = comment; }
}