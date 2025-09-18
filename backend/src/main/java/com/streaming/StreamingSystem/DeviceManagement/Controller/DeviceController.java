package com.streaming.StreamingSystem.DeviceManagement.Controller;

import com.streaming.StreamingSystem.DeviceManagement.Entity.Device;
import com.streaming.StreamingSystem.DeviceManagement.DTO.Request.DeviceRequestDto;
import com.streaming.StreamingSystem.DeviceManagement.DTO.Response.DeviceResponseDto;
import com.streaming.StreamingSystem.DeviceManagement.Service.DeviceService;
import com.streaming.StreamingSystem.Common.Controller.ABaseController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/devicemanagement/device")
@Tag(name = "Device Management", description = "Operaciones para gestionar Device")
public class DeviceController extends ABaseController<Device, String, DeviceRequestDto, DeviceResponseDto, DeviceService> {
    
    public DeviceController(DeviceService service) {
        super(service);
    }
}