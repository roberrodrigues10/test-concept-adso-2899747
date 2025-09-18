package com.streaming.StreamingSystem.ContentCategories.Controller;

import com.streaming.StreamingSystem.ContentCategories.Entity.Category;
import com.streaming.StreamingSystem.ContentCategories.DTO.Request.CategoryRequestDto;
import com.streaming.StreamingSystem.ContentCategories.DTO.Response.CategoryResponseDto;
import com.streaming.StreamingSystem.ContentCategories.Service.CategoryService;
import com.streaming.StreamingSystem.Common.Controller.ABaseController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/contentcategories/category")
@Tag(name = "Category Management", description = "Operaciones para gestionar Category")
public class CategoryController extends ABaseController<Category, String, CategoryRequestDto, CategoryResponseDto, CategoryService> {
    
    public CategoryController(CategoryService service) {
        super(service);
    }
}