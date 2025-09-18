package com.streaming.StreamingSystem.ContentManagement.Controller;

import com.streaming.StreamingSystem.ContentManagement.Entity.Season;
import com.streaming.StreamingSystem.ContentManagement.DTO.Request.SeasonRequestDto;
import com.streaming.StreamingSystem.ContentManagement.DTO.Response.SeasonResponseDto;
import com.streaming.StreamingSystem.ContentManagement.Service.SeasonService;
import com.streaming.StreamingSystem.Common.Controller.ABaseController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/contentmanagement/season")
@Tag(name = "Season Management", description = "Operaciones para gestionar Season")
public class SeasonController extends ABaseController<Season, String, SeasonRequestDto, SeasonResponseDto, SeasonService> {
    
    public SeasonController(SeasonService service) {
        super(service);
    }
}