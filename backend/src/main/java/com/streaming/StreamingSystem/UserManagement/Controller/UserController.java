package com.streaming.StreamingSystem.UserManagement.Controller;

import com.streaming.StreamingSystem.UserManagement.Entity.User;
import com.streaming.StreamingSystem.UserManagement.DTO.Request.UserRequestDto;
import com.streaming.StreamingSystem.UserManagement.DTO.Response.UserResponseDto;
import com.streaming.StreamingSystem.UserManagement.Service.UserService;
import com.streaming.StreamingSystem.Common.Controller.ABaseController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/usermanagement/user")
@Tag(name = "User Management", description = "Operaciones para gestionar User")
public class UserController extends ABaseController<User, String, UserRequestDto, UserResponseDto, UserService> {
    
    public UserController(UserService service) {
        super(service);
    }
}