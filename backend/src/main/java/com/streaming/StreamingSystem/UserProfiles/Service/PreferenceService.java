package com.streaming.StreamingSystem.UserProfiles.Service;

import com.streaming.StreamingSystem.UserProfiles.Entity.Preference;
import com.streaming.StreamingSystem.UserProfiles.DTO.Request.PreferenceRequestDto;
import com.streaming.StreamingSystem.UserProfiles.DTO.Response.PreferenceResponseDto;
import com.streaming.StreamingSystem.UserProfiles.Repository.PreferenceRepository;
import com.streaming.StreamingSystem.Common.Service.ABaseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PreferenceService extends ABaseService<Preference, String, PreferenceRequestDto, PreferenceResponseDto> {
    
    @Autowired
    private PreferenceRepository repository;
    
    @Override
    protected PreferenceRepository getRepository() {
        return repository;
    }
    
    @Override
    protected PreferenceResponseDto convertToResponseDto(Preference entity) {
        PreferenceResponseDto dto = new PreferenceResponseDto();
        dto.setId(entity.getId());
        dto.setCreatedAt(entity.getCreatedAt());
        dto.setCreatedBy(entity.getCreatedBy());
        dto.setUpdatedAt(entity.getUpdatedAt());
        dto.setUpdatedBy(entity.getUpdatedBy());
        dto.setStatus(entity.getStatus());
        
        dto.setUserId(entity.getUserId());
        dto.setContentTypePreference(entity.getContentTypePreference());
        dto.setLanguagePreference(entity.getLanguagePreference());
        dto.setQualityPreference(entity.getQualityPreference());
        
        return dto;
    }
    
    @Override
    protected Preference convertToEntity(PreferenceRequestDto requestDto) {
        Preference entity = new Preference();
        
        entity.setUserId(requestDto.getUserId());
        entity.setContentTypePreference(requestDto.getContentTypePreference());
        entity.setLanguagePreference(requestDto.getLanguagePreference());
        entity.setQualityPreference(requestDto.getQualityPreference());
        
        return entity;
    }
    
    @Override
    protected void updateEntityFromDto(Preference entity, PreferenceRequestDto requestDto) {
        if (requestDto.getUserId() != null) entity.setUserId(requestDto.getUserId());
        if (requestDto.getContentTypePreference() != null) entity.setContentTypePreference(requestDto.getContentTypePreference());
        if (requestDto.getLanguagePreference() != null) entity.setLanguagePreference(requestDto.getLanguagePreference());
        if (requestDto.getQualityPreference() != null) entity.setQualityPreference(requestDto.getQualityPreference());
    }
}