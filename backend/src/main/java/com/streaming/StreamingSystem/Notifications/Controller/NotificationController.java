package com.streaming.StreamingSystem.Notifications.Controller;

import com.streaming.StreamingSystem.Notifications.Entity.Notification;
import com.streaming.StreamingSystem.Notifications.DTO.Request.NotificationRequestDto;
import com.streaming.StreamingSystem.Notifications.DTO.Response.NotificationResponseDto;
import com.streaming.StreamingSystem.Notifications.Service.NotificationService;
import com.streaming.StreamingSystem.Common.Controller.ABaseController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/notifications/notification")
@Tag(name = "Notification Management", description = "Operaciones para gestionar Notification")
public class NotificationController extends ABaseController<Notification, String, NotificationRequestDto, NotificationResponseDto, NotificationService> {
    
    public NotificationController(NotificationService service) {
        super(service);
    }
}