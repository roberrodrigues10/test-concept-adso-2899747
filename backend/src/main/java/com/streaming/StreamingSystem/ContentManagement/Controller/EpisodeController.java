package com.streaming.StreamingSystem.ContentManagement.Controller;

import com.streaming.StreamingSystem.ContentManagement.Entity.Episode;
import com.streaming.StreamingSystem.ContentManagement.DTO.Request.EpisodeRequestDto;
import com.streaming.StreamingSystem.ContentManagement.DTO.Response.EpisodeResponseDto;
import com.streaming.StreamingSystem.ContentManagement.Service.EpisodeService;
import com.streaming.StreamingSystem.Common.Controller.ABaseController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/contentmanagement/episode")
@Tag(name = "Episode Management", description = "Operaciones para gestionar Episode")
public class EpisodeController extends ABaseController<Episode, String, EpisodeRequestDto, EpisodeResponseDto, EpisodeService> {
    
    public EpisodeController(EpisodeService service) {
        super(service);
    }
}