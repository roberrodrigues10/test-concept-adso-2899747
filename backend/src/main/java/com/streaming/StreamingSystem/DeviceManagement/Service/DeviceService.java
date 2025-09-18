package com.streaming.StreamingSystem.DeviceManagement.Service;

import com.streaming.StreamingSystem.DeviceManagement.Entity.Device;
import com.streaming.StreamingSystem.DeviceManagement.DTO.Request.DeviceRequestDto;
import com.streaming.StreamingSystem.DeviceManagement.DTO.Response.DeviceResponseDto;
import com.streaming.StreamingSystem.DeviceManagement.Repository.DeviceRepository;
import com.streaming.StreamingSystem.Common.Service.ABaseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DeviceService extends ABaseService<Device, String, DeviceRequestDto, DeviceResponseDto> {
    
    @Autowired
    private DeviceRepository repository;
    
    @Override
    protected DeviceRepository getRepository() {
        return repository;
    }
    
    @Override
    protected DeviceResponseDto convertToResponseDto(Device entity) {
        DeviceResponseDto dto = new DeviceResponseDto();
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
    protected Device convertToEntity(DeviceRequestDto requestDto) {
        Device entity = new Device();
        
        // Mapear campos específicos de la entidad
        // Se completarán según las necesidades de cada entidad
        
        return entity;
    }
    
    @Override
    protected void updateEntityFromDto(Device entity, DeviceRequestDto requestDto) {
        // Actualizar campos específicos de la entidad
        // Se completarán según las necesidades de cada entidad
    }
}