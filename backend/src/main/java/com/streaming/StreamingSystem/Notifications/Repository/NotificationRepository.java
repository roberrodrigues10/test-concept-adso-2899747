package com.streaming.StreamingSystem.Notifications.Repository;

import com.streaming.StreamingSystem.Notifications.Entity.Notification;
import com.streaming.StreamingSystem.Common.IRepository.IBaseRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NotificationRepository extends IBaseRepository<Notification, String> {
}
