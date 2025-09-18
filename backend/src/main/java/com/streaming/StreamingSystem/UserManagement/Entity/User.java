package com.streaming.StreamingSystem.UserManagement.Entity;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import com.streaming.StreamingSystem.Common.Entity.ABaseEntity;
import java.time.LocalDate;

@Entity
@Table(name = "user", schema = "usermanagement")
@Schema(name = "User", description = "Entidad que representa un usuario del sistema")
public class User extends ABaseEntity {
    
    @NotBlank(message = "El nombre de usuario es obligatorio")
    @Size(min = 3, max = 50, message = "El nombre de usuario debe tener entre 3 y 50 caracteres")
    @Column(name = "username", unique = true, nullable = false, length = 50)
    @Schema(description = "Nombre de usuario único", example = "johndoe")
    private String username;
    
    @NotBlank(message = "El email es obligatorio")
    @Email(message = "El formato del email no es válido")
    @Size(max = 100, message = "El email no puede exceder 100 caracteres")
    @Column(name = "email", unique = true, nullable = false, length = 100)
    @Schema(description = "Email del usuario", example = "john.doe@example.com")
    private String email;
    
    @NotBlank(message = "La contraseña es obligatoria")
    @Size(min = 8, message = "La contraseña debe tener al menos 8 caracteres")
    @Column(name = "password_hash", nullable = false)
    @Schema(description = "Hash de la contraseña", example = "$2a$10$...")
    private String passwordHash;
    
    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 50, message = "El nombre no puede exceder 50 caracteres")
    @Column(name = "first_name", nullable = false, length = 50)
    @Schema(description = "Nombre del usuario", example = "John")
    private String firstName;
    
    @NotBlank(message = "El apellido es obligatorio")
    @Size(max = 50, message = "El apellido no puede exceder 50 caracteres")
    @Column(name = "last_name", nullable = false, length = 50)
    @Schema(description = "Apellido del usuario", example = "Doe")
    private String lastName;
    
    @Size(max = 20, message = "El teléfono no puede exceder 20 caracteres")
    @Column(name = "phone", length = 20)
    @Schema(description = "Número de teléfono", example = "+1234567890")
    private String phone;
    
    @Past(message = "La fecha de nacimiento debe ser en el pasado")
    @Column(name = "birth_date")
    @Schema(description = "Fecha de nacimiento", example = "1990-01-01")
    private LocalDate birthDate;
    
    @Size(max = 10, message = "El género no puede exceder 10 caracteres")
    @Column(name = "gender", length = 10)
    @Schema(description = "Género del usuario", example = "MALE")
    private String gender;
    
    // Constructores
    public User() {}
    
    public User(String username, String email, String passwordHash, String firstName, String lastName) {
        this.username = username;
        this.email = email;
        this.passwordHash = passwordHash;
        this.firstName = firstName;
        this.lastName = lastName;
    }
    
    // Getters y Setters
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public String getPasswordHash() { return passwordHash; }
    public void setPasswordHash(String passwordHash) { this.passwordHash = passwordHash; }
    
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    
    public LocalDate getBirthDate() { return birthDate; }
    public void setBirthDate(LocalDate birthDate) { this.birthDate = birthDate; }
    
    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }
}