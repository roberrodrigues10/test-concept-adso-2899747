package com.streaming.StreamingSystem.UserManagement.Controller;

import com.streaming.StreamingSystem.UserManagement.Entity.Profile;
import com.streaming.StreamingSystem.UserManagement.DTO.Request.ProfileRequestDto;
import com.streaming.StreamingSystem.UserManagement.DTO.Response.ProfileResponseDto;
import com.streaming.StreamingSystem.UserManagement.Service.ProfileService;
import com.streaming.StreamingSystem.Common.Controller.ABaseController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/usermanagement/profile")
@Tag(name = "Profile Management", description = "Operaciones para gestionar Profile")
public class ProfileController extends ABaseController<Profile, String, ProfileRequestDto, ProfileResponseDto, ProfileService> {
    
    public ProfileController(ProfileService service) {
        super(service);
    }
}