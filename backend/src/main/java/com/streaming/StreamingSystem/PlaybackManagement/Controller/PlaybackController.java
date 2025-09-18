package com.streaming.StreamingSystem.PlaybackManagement.Controller;

import com.streaming.StreamingSystem.PlaybackManagement.Entity.Playback;
import com.streaming.StreamingSystem.PlaybackManagement.DTO.Request.PlaybackRequestDto;
import com.streaming.StreamingSystem.PlaybackManagement.DTO.Response.PlaybackResponseDto;
import com.streaming.StreamingSystem.PlaybackManagement.Service.PlaybackService;
import com.streaming.StreamingSystem.Common.Controller.ABaseController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/playbackmanagement/playback")
@Tag(name = "Playback Management", description = "Operaciones para gestionar Playback")
public class PlaybackController extends ABaseController<Playback, String, PlaybackRequestDto, PlaybackResponseDto, PlaybackService> {
    
    public PlaybackController(PlaybackService service) {
        super(service);
    }
}