package com.streaming.StreamingSystem.ContentManagement.Controller;

import com.streaming.StreamingSystem.ContentManagement.Entity.Serie;
import com.streaming.StreamingSystem.ContentManagement.DTO.Request.SerieRequestDto;
import com.streaming.StreamingSystem.ContentManagement.DTO.Response.SerieResponseDto;
import com.streaming.StreamingSystem.ContentManagement.Service.SerieService;
import com.streaming.StreamingSystem.Common.Controller.ABaseController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/contentmanagement/serie")
@Tag(name = "Serie Management", description = "Operaciones para gestionar Serie")
public class SerieController extends ABaseController<Serie, String, SerieRequestDto, SerieResponseDto, SerieService> {
    
    public SerieController(SerieService service) {
        super(service);
    }
}