package com.streaming.StreamingSystem.ContentLibrary.Service;

import com.streaming.StreamingSystem.ContentLibrary.Entity.Rating;
import com.streaming.StreamingSystem.ContentLibrary.DTO.Request.RatingRequestDto;
import com.streaming.StreamingSystem.ContentLibrary.DTO.Response.RatingResponseDto;
import com.streaming.StreamingSystem.ContentLibrary.Repository.RatingRepository;
import com.streaming.StreamingSystem.Common.Service.ABaseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RatingService extends ABaseService<Rating, String, RatingRequestDto, RatingResponseDto> {
    
    @Autowired
    private RatingRepository repository;
    
    @Override
    protected RatingRepository getRepository() {
        return repository;
    }
    
    @Override
    protected RatingResponseDto convertToResponseDto(Rating entity) {
        RatingResponseDto dto = new RatingResponseDto();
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
    protected Rating convertToEntity(RatingRequestDto requestDto) {
        Rating entity = new Rating();
        
        // Mapear campos específicos de la entidad
        // Se completarán según las necesidades de cada entidad
        
        return entity;
    }
    
    @Override
    protected void updateEntityFromDto(Rating entity, RatingRequestDto requestDto) {
        // Actualizar campos específicos de la entidad
        // Se completarán según las necesidades de cada entidad
    }
}