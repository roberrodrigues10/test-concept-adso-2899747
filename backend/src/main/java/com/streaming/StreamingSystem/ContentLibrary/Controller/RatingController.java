package com.streaming.StreamingSystem.ContentLibrary.Controller;

import com.streaming.StreamingSystem.ContentLibrary.Entity.Rating;
import com.streaming.StreamingSystem.ContentLibrary.DTO.Request.RatingRequestDto;
import com.streaming.StreamingSystem.ContentLibrary.DTO.Response.RatingResponseDto;
import com.streaming.StreamingSystem.ContentLibrary.Service.RatingService;
import com.streaming.StreamingSystem.Common.Controller.ABaseController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/contentlibrary/rating")
@Tag(name = "Rating Management", description = "Operaciones para gestionar Rating")
public class RatingController extends ABaseController<Rating, String, RatingRequestDto, RatingResponseDto, RatingService> {
    
    public RatingController(RatingService service) {
        super(service);
    }
}