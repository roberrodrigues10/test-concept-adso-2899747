package com.streaming.StreamingSystem.ContentManagement.Repository;

import com.streaming.StreamingSystem.ContentManagement.Entity.Season;
import com.streaming.StreamingSystem.Common.IRepository.IBaseRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SeasonRepository extends IBaseRepository<Season, String> {
}
