package com.streaming.StreamingSystem.UserManagement.Repository;

import com.streaming.StreamingSystem.UserManagement.Entity.Subscription;
import com.streaming.StreamingSystem.Common.IRepository.IBaseRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SubscriptionRepository extends IBaseRepository<Subscription, String> {
}
