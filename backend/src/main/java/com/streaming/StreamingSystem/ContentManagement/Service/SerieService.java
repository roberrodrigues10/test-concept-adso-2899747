package com.streaming.StreamingSystem.ContentManagement.Service;

import com.streaming.StreamingSystem.ContentManagement.Entity.Serie;
import com.streaming.StreamingSystem.ContentManagement.DTO.Request.SerieRequestDto;
import com.streaming.StreamingSystem.ContentManagement.DTO.Response.SerieResponseDto;
import com.streaming.StreamingSystem.ContentManagement.Repository.SerieRepository;
import com.streaming.StreamingSystem.Common.Service.ABaseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SerieService extends ABaseService<Serie, String, SerieRequestDto, SerieResponseDto> {
    
    @Autowired
    private SerieRepository repository;
    
    @Override
    protected SerieRepository getRepository() {
        return repository;
    }
    
    @Override
    protected SerieResponseDto convertToResponseDto(Serie entity) {
        SerieResponseDto dto = new SerieResponseDto();
        dto.setId(entity.getId());
        dto.setCreatedAt(entity.getCreatedAt());
        dto.setCreatedBy(entity.getCreatedBy());
        dto.setUpdatedAt(entity.getUpdatedAt());
        dto.setUpdatedBy(entity.getUpdatedBy());
        dto.setStatus(entity.getStatus());
        
        dto.setTitle(entity.getTitle());
        dto.setDescription(entity.getDescription());
        dto.setTotalSeasons(entity.getTotalSeasons());
        dto.setSerieStatus(entity.getSerieStatus());
        dto.setPosterUrl(entity.getPosterUrl());
        
        return dto;
    }
    
    @Override
    protected Serie convertToEntity(SerieRequestDto requestDto) {
        Serie entity = new Serie();
        
        entity.setTitle(requestDto.getTitle());
        entity.setDescription(requestDto.getDescription());
        entity.setTotalSeasons(requestDto.getTotalSeasons());
        entity.setSerieStatus(requestDto.getSerieStatus());
        entity.setPosterUrl(requestDto.getPosterUrl());
        
        return entity;
    }
    
    @Override
    protected void updateEntityFromDto(Serie entity, SerieRequestDto requestDto) {
        if (requestDto.getTitle() != null) entity.setTitle(requestDto.getTitle());
        if (requestDto.getDescription() != null) entity.setDescription(requestDto.getDescription());
        if (requestDto.getTotalSeasons() != null) entity.setTotalSeasons(requestDto.getTotalSeasons());
        if (requestDto.getSerieStatus() != null) entity.setSerieStatus(requestDto.getSerieStatus());
        if (requestDto.getPosterUrl() != null) entity.setPosterUrl(requestDto.getPosterUrl());
    }
}