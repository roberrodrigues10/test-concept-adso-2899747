package com.streaming.StreamingSystem.ContentManagement.Repository;

import com.streaming.StreamingSystem.ContentManagement.Entity.Content;
import com.streaming.StreamingSystem.Common.IRepository.IBaseRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ContentRepository extends IBaseRepository<Content, String> {
}
