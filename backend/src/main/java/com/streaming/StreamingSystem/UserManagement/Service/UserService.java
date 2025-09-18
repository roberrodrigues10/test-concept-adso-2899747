package com.streaming.StreamingSystem.UserManagement.Service;

import com.streaming.StreamingSystem.UserManagement.Entity.User;
import com.streaming.StreamingSystem.UserManagement.DTO.Request.UserRequestDto;
import com.streaming.StreamingSystem.UserManagement.DTO.Response.UserResponseDto;
import com.streaming.StreamingSystem.UserManagement.Repository.UserRepository;
import com.streaming.StreamingSystem.Common.Service.ABaseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService extends ABaseService<User, String, UserRequestDto, UserResponseDto> {
    
    @Autowired
    private UserRepository repository;
    
    @Override
    protected UserRepository getRepository() {
        return repository;
    }
    
    @Override
    protected UserResponseDto convertToResponseDto(User entity) {
        UserResponseDto dto = new UserResponseDto();
        dto.setId(entity.getId());
        dto.setCreatedAt(entity.getCreatedAt());
        dto.setCreatedBy(entity.getCreatedBy());
        dto.setUpdatedAt(entity.getUpdatedAt());
        dto.setUpdatedBy(entity.getUpdatedBy());
        dto.setStatus(entity.getStatus());
        
        // Mapear campos específicos de la entidad
        dto.setUsername(entity.getUsername());
        dto.setEmail(entity.getEmail());
        dto.setFirstName(entity.getFirstName());
        dto.setLastName(entity.getLastName());
        dto.setPhone(entity.getPhone());
        dto.setBirthDate(entity.getBirthDate());
        dto.setGender(entity.getGender());
        
        return dto;
    }
    
    @Override
    protected User convertToEntity(UserRequestDto requestDto) {
        User entity = new User();
        
        // Mapear campos específicos de la entidad
        entity.setUsername(requestDto.getUsername());
        entity.setEmail(requestDto.getEmail());
        entity.setPasswordHash(requestDto.getPassword()); // En producción, hashear la contraseña
        entity.setFirstName(requestDto.getFirstName());
        entity.setLastName(requestDto.getLastName());
        entity.setPhone(requestDto.getPhone());
        entity.setBirthDate(requestDto.getBirthDate());
        entity.setGender(requestDto.getGender());
        
        return entity;
    }
    
    @Override
    protected void updateEntityFromDto(User entity, UserRequestDto requestDto) {
        // Actualizar campos específicos de la entidad
        // Se completarán según las necesidades de cada entidad
    }
}