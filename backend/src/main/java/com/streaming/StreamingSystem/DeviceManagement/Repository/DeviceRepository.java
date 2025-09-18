package com.streaming.StreamingSystem.DeviceManagement.Repository;

import com.streaming.StreamingSystem.DeviceManagement.Entity.Device;
import com.streaming.StreamingSystem.Common.IRepository.IBaseRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DeviceRepository extends IBaseRepository<Device, String> {
}
