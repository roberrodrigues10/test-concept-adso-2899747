package com.streaming.StreamingSystem.UserManagement.Repository;

import com.streaming.StreamingSystem.UserManagement.Entity.User;
import com.streaming.StreamingSystem.Common.IRepository.IBaseRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends IBaseRepository<User, String> {
}
