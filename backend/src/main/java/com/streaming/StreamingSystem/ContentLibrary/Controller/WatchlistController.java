package com.streaming.StreamingSystem.ContentLibrary.Controller;

import com.streaming.StreamingSystem.ContentLibrary.Entity.Watchlist;
import com.streaming.StreamingSystem.ContentLibrary.DTO.Request.WatchlistRequestDto;
import com.streaming.StreamingSystem.ContentLibrary.DTO.Response.WatchlistResponseDto;
import com.streaming.StreamingSystem.ContentLibrary.Service.WatchlistService;
import com.streaming.StreamingSystem.Common.Controller.ABaseController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/contentlibrary/watchlist")
@Tag(name = "Watchlist Management", description = "Operaciones para gestionar Watchlist")
public class WatchlistController extends ABaseController<Watchlist, String, WatchlistRequestDto, WatchlistResponseDto, WatchlistService> {
    
    public WatchlistController(WatchlistService service) {
        super(service);
    }
}