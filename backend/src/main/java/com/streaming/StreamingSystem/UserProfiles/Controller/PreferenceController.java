package com.streaming.StreamingSystem.UserProfiles.Controller;

import com.streaming.StreamingSystem.UserProfiles.Entity.Preference;
import com.streaming.StreamingSystem.UserProfiles.DTO.Request.PreferenceRequestDto;
import com.streaming.StreamingSystem.UserProfiles.DTO.Response.PreferenceResponseDto;
import com.streaming.StreamingSystem.UserProfiles.Service.PreferenceService;
import com.streaming.StreamingSystem.Common.Controller.ABaseController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/userprofiles/preference")
@Tag(name = "Preference Management", description = "Operaciones para gestionar Preference")
public class PreferenceController extends ABaseController<Preference, String, PreferenceRequestDto, PreferenceResponseDto, PreferenceService> {
    
    public PreferenceController(PreferenceService service) {
        super(service);
    }
}