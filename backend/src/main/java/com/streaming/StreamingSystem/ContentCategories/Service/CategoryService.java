package com.streaming.StreamingSystem.ContentCategories.Service;

import com.streaming.StreamingSystem.ContentCategories.Entity.Category;
import com.streaming.StreamingSystem.ContentCategories.DTO.Request.CategoryRequestDto;
import com.streaming.StreamingSystem.ContentCategories.DTO.Response.CategoryResponseDto;
import com.streaming.StreamingSystem.ContentCategories.Repository.CategoryRepository;
import com.streaming.StreamingSystem.Common.Service.ABaseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CategoryService extends ABaseService<Category, String, CategoryRequestDto, CategoryResponseDto> {
    
    @Autowired
    private CategoryRepository repository;
    
    @Override
    protected CategoryRepository getRepository() {
        return repository;
    }
    
    @Override
    protected CategoryResponseDto convertToResponseDto(Category entity) {
        CategoryResponseDto dto = new CategoryResponseDto();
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
    protected Category convertToEntity(CategoryRequestDto requestDto) {
        Category entity = new Category();
        
        // Mapear campos específicos de la entidad
        // Se completarán según las necesidades de cada entidad
        
        return entity;
    }
    
    @Override
    protected void updateEntityFromDto(Category entity, CategoryRequestDto requestDto) {
        // Actualizar campos específicos de la entidad
        // Se completarán según las necesidades de cada entidad
    }
}