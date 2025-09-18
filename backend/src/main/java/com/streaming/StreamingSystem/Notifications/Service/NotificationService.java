package com.streaming.StreamingSystem.Notifications.Service;

import com.streaming.StreamingSystem.Notifications.Entity.Notification;
import com.streaming.StreamingSystem.Notifications.DTO.Request.NotificationRequestDto;
import com.streaming.StreamingSystem.Notifications.DTO.Response.NotificationResponseDto;
import com.streaming.StreamingSystem.Notifications.Repository.NotificationRepository;
import com.streaming.StreamingSystem.Common.Service.ABaseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class NotificationService extends ABaseService<Notification, String, NotificationRequestDto, NotificationResponseDto> {
    
    @Autowired
    private NotificationRepository repository;
    
    @Override
    protected NotificationRepository getRepository() {
        return repository;
    }
    
    @Override
    protected NotificationResponseDto convertToResponseDto(Notification entity) {
        NotificationResponseDto dto = new NotificationResponseDto();
        dto.setId(entity.getId());
        dto.setCreatedAt(entity.getCreatedAt());
        dto.setCreatedBy(entity.getCreatedBy());
        dto.setUpdatedAt(entity.getUpdatedAt());
        dto.setUpdatedBy(entity.getUpdatedBy());
        dto.setStatus(entity.getStatus());
        
        dto.setUserId(entity.getUserId());
        dto.setMessage(entity.getMessage());
        dto.setSentAt(entity.getSentAt());
        dto.setNotificationStatus(entity.getNotificationStatus());
        dto.setType(entity.getType());
        
        return dto;
    }
    
    @Override
    protected Notification convertToEntity(NotificationRequestDto requestDto) {
        Notification entity = new Notification();
        
        entity.setUserId(requestDto.getUserId());
        entity.setMessage(requestDto.getMessage());
        entity.setSentAt(requestDto.getSentAt());
        entity.setNotificationStatus(requestDto.getNotificationStatus());
        entity.setType(requestDto.getType());
        
        return entity;
    }
    
    @Override
    protected void updateEntityFromDto(Notification entity, NotificationRequestDto requestDto) {
        if (requestDto.getUserId() != null) entity.setUserId(requestDto.getUserId());
        if (requestDto.getMessage() != null) entity.setMessage(requestDto.getMessage());
        if (requestDto.getSentAt() != null) entity.setSentAt(requestDto.getSentAt());
        if (requestDto.getNotificationStatus() != null) entity.setNotificationStatus(requestDto.getNotificationStatus());
        if (requestDto.getType() != null) entity.setType(requestDto.getType());
    }
}