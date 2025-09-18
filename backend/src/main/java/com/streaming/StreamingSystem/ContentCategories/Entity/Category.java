package com.streaming.StreamingSystem.ContentCategories.Entity;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import com.streaming.StreamingSystem.Common.Entity.ABaseEntity;

@Entity
@Table(name = "category", schema = "contentcategories")
@Schema(name = "Category", description = "Entidad que representa una categoría de contenido")
public class Category extends ABaseEntity {
    
    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 100, message = "El nombre no puede exceder 100 caracteres")
    @Column(name = "name", unique = true, nullable = false, length = 100)
    @Schema(description = "Nombre de la categoría", example = "Acción")
    private String name;
    
    @Size(max = 500, message = "La descripción no puede exceder 500 caracteres")
    @Column(name = "description", length = 500)
    @Schema(description = "Descripción de la categoría", example = "Películas de acción y aventura")
    private String description;
    
    // Constructores
    public Category() {}
    
    public Category(String name, String description) {
        this.name = name;
        this.description = description;
    }
    
    // Getters y Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}