package com.streaming.StreamingSystem.ContentManagement.Service;

import com.streaming.StreamingSystem.ContentManagement.Entity.Content;
import com.streaming.StreamingSystem.ContentManagement.DTO.Request.ContentRequestDto;
import com.streaming.StreamingSystem.ContentManagement.DTO.Response.ContentResponseDto;
import com.streaming.StreamingSystem.ContentManagement.Repository.ContentRepository;
import com.streaming.StreamingSystem.Common.Service.ABaseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ContentService extends ABaseService<Content, String, ContentRequestDto, ContentResponseDto> {
    
    @Autowired
    private ContentRepository repository;
    
    @Override
    protected ContentRepository getRepository() {
        return repository;
    }
    
    @Override
    protected ContentResponseDto convertToResponseDto(Content entity) {
        ContentResponseDto dto = new ContentResponseDto();
        dto.setId(entity.getId());
        dto.setCreatedAt(entity.getCreatedAt());
        dto.setCreatedBy(entity.getCreatedBy());
        dto.setUpdatedAt(entity.getUpdatedAt());
        dto.setUpdatedBy(entity.getUpdatedBy());
        dto.setStatus(entity.getStatus());
        
        dto.setTitle(entity.getTitle());
        dto.setDescription(entity.getDescription());
        dto.setDuration(entity.getDuration());
        dto.setReleaseDate(entity.getReleaseDate());
        dto.setContentType(entity.getContentType());
        dto.setRating(entity.getRating());
        dto.setPosterUrl(entity.getPosterUrl());
        dto.setTrailerUrl(entity.getTrailerUrl());
        
        return dto;
    }
    
    @Override
    protected Content convertToEntity(ContentRequestDto requestDto) {
        Content entity = new Content();
        
        entity.setTitle(requestDto.getTitle());
        entity.setDescription(requestDto.getDescription());
        entity.setDuration(requestDto.getDuration());
        entity.setReleaseDate(requestDto.getReleaseDate());
        entity.setContentType(requestDto.getContentType());
        entity.setRating(requestDto.getRating());
        entity.setPosterUrl(requestDto.getPosterUrl());
        entity.setTrailerUrl(requestDto.getTrailerUrl());
        
        return entity;
    }
    
    @Override
    protected void updateEntityFromDto(Content entity, ContentRequestDto requestDto) {
        if (requestDto.getTitle() != null) entity.setTitle(requestDto.getTitle());
        if (requestDto.getDescription() != null) entity.setDescription(requestDto.getDescription());
        if (requestDto.getDuration() != null) entity.setDuration(requestDto.getDuration());
        if (requestDto.getReleaseDate() != null) entity.setReleaseDate(requestDto.getReleaseDate());
        if (requestDto.getContentType() != null) entity.setContentType(requestDto.getContentType());
        if (requestDto.getRating() != null) entity.setRating(requestDto.getRating());
        if (requestDto.getPosterUrl() != null) entity.setPosterUrl(requestDto.getPosterUrl());
        if (requestDto.getTrailerUrl() != null) entity.setTrailerUrl(requestDto.getTrailerUrl());
    }
}