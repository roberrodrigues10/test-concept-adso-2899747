package com.streaming.StreamingSystem.ContentManagement.Controller;

import com.streaming.StreamingSystem.ContentManagement.Entity.Content;
import com.streaming.StreamingSystem.ContentManagement.DTO.Request.ContentRequestDto;
import com.streaming.StreamingSystem.ContentManagement.DTO.Response.ContentResponseDto;
import com.streaming.StreamingSystem.ContentManagement.Service.ContentService;
import com.streaming.StreamingSystem.Common.Controller.ABaseController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/contentmanagement/content")
@Tag(name = "Content Management", description = "Operaciones para gestionar Content")
public class ContentController extends ABaseController<Content, String, ContentRequestDto, ContentResponseDto, ContentService> {
    
    public ContentController(ContentService service) {
        super(service);
    }
}