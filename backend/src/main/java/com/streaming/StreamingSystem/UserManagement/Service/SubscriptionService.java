package com.streaming.StreamingSystem.UserManagement.Service;

import com.streaming.StreamingSystem.UserManagement.Entity.Subscription;
import com.streaming.StreamingSystem.UserManagement.DTO.Request.SubscriptionRequestDto;
import com.streaming.StreamingSystem.UserManagement.DTO.Response.SubscriptionResponseDto;
import com.streaming.StreamingSystem.UserManagement.Repository.SubscriptionRepository;
import com.streaming.StreamingSystem.Common.Service.ABaseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SubscriptionService extends ABaseService<Subscription, String, SubscriptionRequestDto, SubscriptionResponseDto> {
    
    @Autowired
    private SubscriptionRepository repository;
    
    @Override
    protected SubscriptionRepository getRepository() {
        return repository;
    }
    
    @Override
    protected SubscriptionResponseDto convertToResponseDto(Subscription entity) {
        SubscriptionResponseDto dto = new SubscriptionResponseDto();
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
    protected Subscription convertToEntity(SubscriptionRequestDto requestDto) {
        Subscription entity = new Subscription();
        
        // Mapear campos específicos de la entidad
        // Se completarán según las necesidades de cada entidad
        
        return entity;
    }
    
    @Override
    protected void updateEntityFromDto(Subscription entity, SubscriptionRequestDto requestDto) {
        // Actualizar campos específicos de la entidad
        // Se completarán según las necesidades de cada entidad
    }
}