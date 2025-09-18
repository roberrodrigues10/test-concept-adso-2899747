package com.streaming.StreamingSystem.UserManagement.Repository;

import com.streaming.StreamingSystem.UserManagement.Entity.Profile;
import com.streaming.StreamingSystem.Common.IRepository.IBaseRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProfileRepository extends IBaseRepository<Profile, String> {
}
