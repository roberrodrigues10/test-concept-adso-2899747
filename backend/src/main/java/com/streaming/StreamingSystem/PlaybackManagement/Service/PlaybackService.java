package com.streaming.StreamingSystem.PlaybackManagement.Service;

import com.streaming.StreamingSystem.PlaybackManagement.Entity.Playback;
import com.streaming.StreamingSystem.PlaybackManagement.DTO.Request.PlaybackRequestDto;
import com.streaming.StreamingSystem.PlaybackManagement.DTO.Response.PlaybackResponseDto;
import com.streaming.StreamingSystem.PlaybackManagement.Repository.PlaybackRepository;
import com.streaming.StreamingSystem.Common.Service.ABaseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PlaybackService extends ABaseService<Playback, String, PlaybackRequestDto, PlaybackResponseDto> {
    
    @Autowired
    private PlaybackRepository repository;
    
    @Override
    protected PlaybackRepository getRepository() {
        return repository;
    }
    
    @Override
    protected PlaybackResponseDto convertToResponseDto(Playback entity) {
        PlaybackResponseDto dto = new PlaybackResponseDto();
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
    protected Playback convertToEntity(PlaybackRequestDto requestDto) {
        Playback entity = new Playback();
        
        // Mapear campos específicos de la entidad
        // Se completarán según las necesidades de cada entidad
        
        return entity;
    }
    
    @Override
    protected void updateEntityFromDto(Playback entity, PlaybackRequestDto requestDto) {
        // Actualizar campos específicos de la entidad
        // Se completarán según las necesidades de cada entidad
    }
}