package com.streaming.StreamingSystem.ContentLibrary.Service;

import com.streaming.StreamingSystem.ContentLibrary.Entity.Watchlist;
import com.streaming.StreamingSystem.ContentLibrary.DTO.Request.WatchlistRequestDto;
import com.streaming.StreamingSystem.ContentLibrary.DTO.Response.WatchlistResponseDto;
import com.streaming.StreamingSystem.ContentLibrary.Repository.WatchlistRepository;
import com.streaming.StreamingSystem.Common.Service.ABaseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class WatchlistService extends ABaseService<Watchlist, String, WatchlistRequestDto, WatchlistResponseDto> {
    
    @Autowired
    private WatchlistRepository repository;
    
    @Override
    protected WatchlistRepository getRepository() {
        return repository;
    }
    
    @Override
    protected WatchlistResponseDto convertToResponseDto(Watchlist entity) {
        WatchlistResponseDto dto = new WatchlistResponseDto();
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
    protected Watchlist convertToEntity(WatchlistRequestDto requestDto) {
        Watchlist entity = new Watchlist();
        
        // Mapear campos específicos de la entidad
        // Se completarán según las necesidades de cada entidad
        
        return entity;
    }
    
    @Override
    protected void updateEntityFromDto(Watchlist entity, WatchlistRequestDto requestDto) {
        // Actualizar campos específicos de la entidad
        // Se completarán según las necesidades de cada entidad
    }
}