package com.streaming.StreamingSystem.UserManagement.Service;

import com.streaming.StreamingSystem.UserManagement.Entity.Profile;
import com.streaming.StreamingSystem.UserManagement.DTO.Request.ProfileRequestDto;
import com.streaming.StreamingSystem.UserManagement.DTO.Response.ProfileResponseDto;
import com.streaming.StreamingSystem.UserManagement.Repository.ProfileRepository;
import com.streaming.StreamingSystem.Common.Service.ABaseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProfileService extends ABaseService<Profile, String, ProfileRequestDto, ProfileResponseDto> {
    
    @Autowired
    private ProfileRepository repository;
    
    @Override
    protected ProfileRepository getRepository() {
        return repository;
    }
    
    @Override
    protected ProfileResponseDto convertToResponseDto(Profile entity) {
        ProfileResponseDto dto = new ProfileResponseDto();
        dto.setId(entity.getId());
        dto.setCreatedAt(entity.getCreatedAt());
        dto.setCreatedBy(entity.getCreatedBy());
        dto.setUpdatedAt(entity.getUpdatedAt());
        dto.setUpdatedBy(entity.getUpdatedBy());
        dto.setStatus(entity.getStatus());
        
        // Mapear campos específicos de la entidad
        // Se completarán según las necesidades de cada entidad
        
        return dto;
    }
    
    @Override
    protected Profile convertToEntity(ProfileRequestDto requestDto) {
        Profile entity = new Profile();
        
        // Mapear campos específicos de la entidad
        // Se completarán según las necesidades de cada entidad
        
        return entity;
    }
    
    @Override
    protected void updateEntityFromDto(Profile entity, ProfileRequestDto requestDto) {
        // Actualizar campos específicos de la entidad
        // Se completarán según las necesidades de cada entidad
    }
}