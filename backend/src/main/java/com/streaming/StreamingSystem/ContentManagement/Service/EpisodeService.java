package com.streaming.StreamingSystem.ContentManagement.Service;

import com.streaming.StreamingSystem.ContentManagement.Entity.Episode;
import com.streaming.StreamingSystem.ContentManagement.DTO.Request.EpisodeRequestDto;
import com.streaming.StreamingSystem.ContentManagement.DTO.Response.EpisodeResponseDto;
import com.streaming.StreamingSystem.ContentManagement.Repository.EpisodeRepository;
import com.streaming.StreamingSystem.Common.Service.ABaseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EpisodeService extends ABaseService<Episode, String, EpisodeRequestDto, EpisodeResponseDto> {
    
    @Autowired
    private EpisodeRepository repository;
    
    @Override
    protected EpisodeRepository getRepository() {
        return repository;
    }
    
    @Override
    protected EpisodeResponseDto convertToResponseDto(Episode entity) {
        EpisodeResponseDto dto = new EpisodeResponseDto();
        dto.setId(entity.getId());
        dto.setCreatedAt(entity.getCreatedAt());
        dto.setCreatedBy(entity.getCreatedBy());
        dto.setUpdatedAt(entity.getUpdatedAt());
        dto.setUpdatedBy(entity.getUpdatedBy());
        dto.setStatus(entity.getStatus());
        
        dto.setTitle(entity.getTitle());
        dto.setSeasonId(entity.getSeasonId());
        dto.setEpisodeNumber(entity.getEpisodeNumber());
        dto.setDuration(entity.getDuration());
        dto.setDescription(entity.getDescription());
        dto.setVideoUrl(entity.getVideoUrl());
        
        return dto;
    }
    
    @Override
    protected Episode convertToEntity(EpisodeRequestDto requestDto) {
        Episode entity = new Episode();
        
        entity.setTitle(requestDto.getTitle());
        entity.setSeasonId(requestDto.getSeasonId());
        entity.setEpisodeNumber(requestDto.getEpisodeNumber());
        entity.setDuration(requestDto.getDuration());
        entity.setDescription(requestDto.getDescription());
        entity.setVideoUrl(requestDto.getVideoUrl());
        
        return entity;
    }
    
    @Override
    protected void updateEntityFromDto(Episode entity, EpisodeRequestDto requestDto) {
        if (requestDto.getTitle() != null) entity.setTitle(requestDto.getTitle());
        if (requestDto.getSeasonId() != null) entity.setSeasonId(requestDto.getSeasonId());
        if (requestDto.getEpisodeNumber() != null) entity.setEpisodeNumber(requestDto.getEpisodeNumber());
        if (requestDto.getDuration() != null) entity.setDuration(requestDto.getDuration());
        if (requestDto.getDescription() != null) entity.setDescription(requestDto.getDescription());
        if (requestDto.getVideoUrl() != null) entity.setVideoUrl(requestDto.getVideoUrl());
    }
}