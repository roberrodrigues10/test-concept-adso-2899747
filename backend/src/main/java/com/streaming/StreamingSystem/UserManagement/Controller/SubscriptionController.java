package com.streaming.StreamingSystem.UserManagement.Controller;

import com.streaming.StreamingSystem.UserManagement.Entity.Subscription;
import com.streaming.StreamingSystem.UserManagement.DTO.Request.SubscriptionRequestDto;
import com.streaming.StreamingSystem.UserManagement.DTO.Response.SubscriptionResponseDto;
import com.streaming.StreamingSystem.UserManagement.Service.SubscriptionService;
import com.streaming.StreamingSystem.Common.Controller.ABaseController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/usermanagement/subscription")
@Tag(name = "Subscription Management", description = "Operaciones para gestionar Subscription")
public class SubscriptionController extends ABaseController<Subscription, String, SubscriptionRequestDto, SubscriptionResponseDto, SubscriptionService> {
    
    public SubscriptionController(SubscriptionService service) {
        super(service);
    }
}