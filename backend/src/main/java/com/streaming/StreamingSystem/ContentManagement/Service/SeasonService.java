package com.streaming.StreamingSystem.ContentManagement.Service;

import com.streaming.StreamingSystem.ContentManagement.Entity.Season;
import com.streaming.StreamingSystem.ContentManagement.DTO.Request.SeasonRequestDto;
import com.streaming.StreamingSystem.ContentManagement.DTO.Response.SeasonResponseDto;
import com.streaming.StreamingSystem.ContentManagement.Repository.SeasonRepository;
import com.streaming.StreamingSystem.Common.Service.ABaseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SeasonService extends ABaseService<Season, String, SeasonRequestDto, SeasonResponseDto> {
    
    @Autowired
    private SeasonRepository repository;
    
    @Override
    protected SeasonRepository getRepository() {
        return repository;
    }
    
    @Override
    protected SeasonResponseDto convertToResponseDto(Season entity) {
        SeasonResponseDto dto = new SeasonResponseDto();
        dto.setId(entity.getId());
        dto.setCreatedAt(entity.getCreatedAt());
        dto.setCreatedBy(entity.getCreatedBy());
        dto.setUpdatedAt(entity.getUpdatedAt());
        dto.setUpdatedBy(entity.getUpdatedBy());
        dto.setStatus(entity.getStatus());
        
        dto.setSeasonNumber(entity.getSeasonNumber());
        dto.setSerieId(entity.getSerieId());
        dto.setTitle(entity.getTitle());
        dto.setDescription(entity.getDescription());
        
        return dto;
    }
    
    @Override
    protected Season convertToEntity(SeasonRequestDto requestDto) {
        Season entity = new Season();
        
        entity.setSeasonNumber(requestDto.getSeasonNumber());
        entity.setSerieId(requestDto.getSerieId());
        entity.setTitle(requestDto.getTitle());
        entity.setDescription(requestDto.getDescription());
        
        return entity;
    }
    
    @Override
    protected void updateEntityFromDto(Season entity, SeasonRequestDto requestDto) {
        if (requestDto.getSeasonNumber() != null) entity.setSeasonNumber(requestDto.getSeasonNumber());
        if (requestDto.getSerieId() != null) entity.setSerieId(requestDto.getSerieId());
        if (requestDto.getTitle() != null) entity.setTitle(requestDto.getTitle());
        if (requestDto.getDescription() != null) entity.setDescription(requestDto.getDescription());
    }
}